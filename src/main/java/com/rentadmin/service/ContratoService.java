
package com.rentadmin.service;

import com.rentadmin.dto.ContratoRequest;
import com.rentadmin.dto.ContratoResponse;
import com.rentadmin.entity.*;
import com.rentadmin.enums.*;
import com.rentadmin.exception.BusinessException;
import com.rentadmin.exception.ResourceNotFoundException;
import com.rentadmin.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ContratoService {

    private final ContratoRepository repository;
    private final LocalRepository localRepository;
    private final InquilinoRepository inquilinoRepository;
    private final PagoRepository pagoRepository;

    @Transactional(readOnly = true)
    public List<ContratoResponse> listar() {
        return repository.findAll()
                .stream()
                .map(this::convertir)
                .toList();
    }

    @Transactional(readOnly = true)
    public ContratoResponse buscar(Long id) {
        return convertir(obtenerContrato(id));
    }

    public ContratoResponse registrar(ContratoRequest request) {

        validarFechas(request);

        if (request.estado() != null
                && request.estado() != EstadoContrato.ACTIVO) {
            throw new BusinessException(
                    "El nuevo contrato debe estar activo");
        }

        Local local = localRepository.findById(request.localId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Local no encontrado"));

        Inquilino inquilino = inquilinoRepository
                .findById(request.inquilinoId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Inquilino no encontrado"));

        if (local.getEstado() != EstadoLocal.DISPONIBLE
                || repository.existsByLocal_IdAndEstado(
                local.getId(), EstadoContrato.ACTIVO)) {

            throw new BusinessException(
                    "El local no está disponible");
        }

        if (!Boolean.TRUE.equals(inquilino.getActivo())) {
            throw new BusinessException(
                    "El inquilino no está activo");
        }

        Contrato contrato = new Contrato();

        contrato.setLocal(local);
        contrato.setInquilino(inquilino);
        contrato.setEstado(EstadoContrato.ACTIVO);

        asignarDatos(contrato, request);

        local.setEstado(EstadoLocal.OCUPADO);
        localRepository.save(local);

        return convertir(repository.save(contrato));
    }

    public ContratoResponse actualizar(
            Long id, ContratoRequest request) {

        Contrato contrato = obtenerContrato(id);

        validarFechas(request);

        if (contrato.getEstado() != EstadoContrato.ACTIVO) {
            throw new BusinessException(
                    "El contrato ya no está activo");
        }

        if (!contrato.getLocal().getId().equals(request.localId())
                || !contrato.getInquilino().getId()
                .equals(request.inquilinoId())) {

            throw new BusinessException(
                    "No se puede cambiar el local o inquilino");
        }

        if (pagoRepository.existsByContrato_Id(id)
                && (!contrato.getFechaInicio()
                .equals(request.fechaInicio())
                || !contrato.getFechaFin()
                .equals(request.fechaFin())
                || contrato.getMontoMensual()
                .compareTo(request.montoMensual()) != 0)) {

            throw new BusinessException(
                    "No se pueden modificar fechas o monto "
                            + "de un contrato con pagos registrados");
        }

        asignarDatos(contrato, request);

        if (request.estado() != null
                && request.estado() != EstadoContrato.ACTIVO) {

            contrato.setEstado(request.estado());

            Local local = contrato.getLocal();
            local.setEstado(EstadoLocal.DISPONIBLE);

            localRepository.save(local);
        }

        return convertir(repository.save(contrato));
    }

    public void eliminar(Long id) {

        Contrato contrato = obtenerContrato(id);

        if (pagoRepository.existsByContrato_Id(id)) {
            throw new BusinessException(
                    "El contrato tiene pagos registrados");
        }

        if (contrato.getEstado() == EstadoContrato.ACTIVO) {

            Local local = contrato.getLocal();
            local.setEstado(EstadoLocal.DISPONIBLE);

            localRepository.save(local);
        }

        repository.delete(contrato);
    }

    private Contrato obtenerContrato(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Contrato no encontrado: " + id));
    }

    private void validarFechas(ContratoRequest request) {

        if (!request.fechaFin().isAfter(request.fechaInicio())) {
            throw new BusinessException(
                    "La fecha de fin debe ser posterior "
                            + "a la fecha de inicio");
        }
    }

    private void asignarDatos(
            Contrato contrato, ContratoRequest request) {

        contrato.setFechaInicio(request.fechaInicio());
        contrato.setFechaFin(request.fechaFin());
        contrato.setMontoMensual(request.montoMensual());
        contrato.setGarantia(request.garantia());
        contrato.setObservaciones(request.observaciones());
    }

    private ContratoResponse convertir(Contrato contrato) {

        return new ContratoResponse(
                contrato.getId(),
                contrato.getLocal().getId(),
                contrato.getLocal().getNombre(),
                contrato.getInquilino().getId(),
                contrato.getInquilino().getNombreCompleto(),
                contrato.getFechaInicio(),
                contrato.getFechaFin(),
                contrato.getMontoMensual(),
                contrato.getGarantia(),
                contrato.getEstado(),
                contrato.getObservaciones()
        );
    }
}
