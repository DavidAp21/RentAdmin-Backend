
package com.rentadmin.service;

import com.rentadmin.dto.PagoRequest;
import com.rentadmin.dto.PagoResponse;
import com.rentadmin.entity.Contrato;
import com.rentadmin.entity.Pago;
import com.rentadmin.enums.EstadoPago;
import com.rentadmin.exception.BusinessException;
import com.rentadmin.exception.ResourceNotFoundException;
import com.rentadmin.repository.ContratoRepository;
import com.rentadmin.repository.PagoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PagoService {

    private final PagoRepository repository;
    private final ContratoRepository contratoRepository;

    @Transactional(readOnly = true)
    public List<PagoResponse> listar() {

        return repository.findAll()
                .stream()
                .map(this::convertir)
                .toList();
    }

    @Transactional(readOnly = true)
    public PagoResponse buscar(Long id) {
        return convertir(obtenerPago(id));
    }

    public PagoResponse registrar(PagoRequest request) {

        Contrato contrato = contratoRepository
                .findById(request.contratoId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Contrato no encontrado"));

        validarPago(contrato, request);

        if (repository.existsByContrato_IdAndFechaVencimiento(
                request.contratoId(), request.fechaVencimiento())) {

            throw new BusinessException(
                    "Ya existe un pago para este vencimiento");
        }

        Pago pago = new Pago();
        pago.setContrato(contrato);

        asignarDatos(pago, request);

        return convertir(repository.save(pago));
    }

    public PagoResponse actualizar(
            Long id, PagoRequest request) {

        Pago pago = obtenerPago(id);

        if (!pago.getContrato().getId()
                .equals(request.contratoId())) {

            throw new BusinessException(
                    "No se puede cambiar el contrato del pago");
        }

        validarPago(pago.getContrato(), request);

        if (repository
                .existsByContrato_IdAndFechaVencimientoAndIdNot(
                        request.contratoId(),
                        request.fechaVencimiento(), id)) {

            throw new BusinessException(
                    "Ya existe un pago para este vencimiento");
        }

        asignarDatos(pago, request);

        return convertir(repository.save(pago));
    }

    public void eliminar(Long id) {

        Pago pago = obtenerPago(id);

        if (pago.getFechaPago() != null) {
            throw new BusinessException(
                    "No se puede eliminar un pago realizado");
        }

        repository.delete(pago);
    }

    private Pago obtenerPago(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Pago no encontrado: " + id));
    }

    private void validarPago(
            Contrato contrato, PagoRequest request) {

        if (request.fechaVencimiento()
                .isBefore(contrato.getFechaInicio())
                || request.fechaVencimiento()
                .isAfter(contrato.getFechaFin())) {

            throw new BusinessException(
                    "El vencimiento está fuera del contrato");
        }

        if (request.monto()
                .compareTo(contrato.getMontoMensual()) != 0) {

            throw new BusinessException(
                    "El monto debe coincidir con la mensualidad");
        }

        if (request.fechaPago() != null
                && request.metodoPago() == null) {

            throw new BusinessException(
                    "Debe indicar el método de pago");
        }

        if (request.fechaPago() == null
                && request.metodoPago() != null) {

            throw new BusinessException(
                    "Debe indicar la fecha de pago");
        }

        if (request.fechaPago() != null
                && request.fechaPago().isAfter(LocalDate.now())) {

            throw new BusinessException(
                    "La fecha de pago no puede ser futura");
        }
    }

    private void asignarDatos(Pago pago, PagoRequest request) {

        pago.setFechaVencimiento(request.fechaVencimiento());
        pago.setFechaPago(request.fechaPago());
        pago.setMonto(request.monto());
        pago.setMetodoPago(request.metodoPago());
        pago.setObservaciones(request.observaciones());
        pago.setEstado(calcularEstado(pago));
    }

    private EstadoPago calcularEstado(Pago pago) {

        if (pago.getFechaPago() != null) {
            return EstadoPago.PAGADO;
        }

        if (pago.getFechaVencimiento().isBefore(LocalDate.now())) {
            return EstadoPago.VENCIDO;
        }

        return EstadoPago.PENDIENTE;
    }

    private PagoResponse convertir(Pago pago) {

        return new PagoResponse(
                pago.getId(),
                pago.getContrato().getId(),
                pago.getContrato().getLocal().getNombre(),
                pago.getContrato().getInquilino().getNombreCompleto(),
                pago.getFechaVencimiento(),
                pago.getFechaPago(),
                pago.getMonto(),
                pago.getMetodoPago(),
                calcularEstado(pago),
                pago.getObservaciones()
        );
    }
}
