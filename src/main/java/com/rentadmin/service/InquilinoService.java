
package com.rentadmin.service;

import com.rentadmin.dto.InquilinoRequest;
import com.rentadmin.entity.Inquilino;
import com.rentadmin.enums.EstadoContrato;
import com.rentadmin.exception.BusinessException;
import com.rentadmin.exception.ResourceNotFoundException;
import com.rentadmin.repository.InquilinoRepository;
import com.rentadmin.repository.ContratoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InquilinoService {

    private final InquilinoRepository repository;
    private final ContratoRepository contratoRepository;

    @Transactional(readOnly = true)
    public List<Inquilino> listar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Inquilino buscar(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Inquilino no encontrado: " + id));
    }

    public Inquilino registrar(InquilinoRequest request) {

        validarDocumento(request);

        if (repository.existsByNumeroDocumento(
                request.numeroDocumento().trim())) {

            throw new BusinessException(
                    "El documento ya se encuentra registrado");
        }

        Inquilino inquilino = new Inquilino();
        asignarDatos(inquilino, request);

        return repository.save(inquilino);
    }

    public Inquilino actualizar(
            Long id, InquilinoRequest request) {

        Inquilino inquilino = buscar(id);

        validarDocumento(request);

        if (!inquilino.getNumeroDocumento().equalsIgnoreCase(
                request.numeroDocumento().trim())
                && repository.existsByNumeroDocumento(
                request.numeroDocumento().trim())) {

            throw new BusinessException(
                    "El documento ya se encuentra registrado");
        }

        if (Boolean.FALSE.equals(request.activo())
                && tieneContratoActivo(id)) {

            throw new BusinessException(
                    "El inquilino tiene un contrato activo");
        }

        asignarDatos(inquilino, request);

        return repository.save(inquilino);
    }

    public void eliminar(Long id) {

        Inquilino inquilino = buscar(id);

        if (!contratoRepository.findByInquilino_Id(id).isEmpty()) {
            throw new BusinessException(
                    "El inquilino tiene contratos registrados");
        }

        repository.delete(inquilino);
    }

    private boolean tieneContratoActivo(Long id) {

        return contratoRepository.findByInquilino_Id(id)
                .stream()
                .anyMatch(contrato ->
                        contrato.getEstado()
                                == EstadoContrato.ACTIVO);
    }

    private void validarDocumento(InquilinoRequest request) {

        String documento = request.numeroDocumento().trim();

        if ("DNI".equals(request.tipoDocumento())
                && !documento.matches("[0-9]{8}")) {

            throw new BusinessException(
                    "El DNI debe tener 8 dígitos");
        }

        if ("RUC".equals(request.tipoDocumento())
                && !documento.matches("[0-9]{11}")) {

            throw new BusinessException(
                    "El RUC debe tener 11 dígitos");
        }
    }

    private void asignarDatos(
            Inquilino inquilino, InquilinoRequest request) {

        inquilino.setNombreCompleto(request.nombreCompleto());
        inquilino.setTipoDocumento(request.tipoDocumento());
        inquilino.setNumeroDocumento(
                request.numeroDocumento().trim());
        inquilino.setTelefono(request.telefono());
        inquilino.setCorreo(request.correo());
        inquilino.setDireccion(request.direccion());

        if (request.activo() != null) {
            inquilino.setActivo(request.activo());
        }
    }
}
