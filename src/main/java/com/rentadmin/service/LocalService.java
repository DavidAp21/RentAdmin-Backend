
package com.rentadmin.service;

import com.rentadmin.dto.LocalRequest;
import com.rentadmin.entity.Local;
import com.rentadmin.enums.EstadoLocal;
import com.rentadmin.exception.BusinessException;
import com.rentadmin.exception.ResourceNotFoundException;
import com.rentadmin.repository.LocalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LocalService {

    private final LocalRepository repository;

    @Transactional(readOnly = true)
    public List<Local> listar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Local buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Local no encontrado: " + id));
    }

    public Local registrar(LocalRequest request) {

        if (repository.existsByCodigo(request.codigo().trim())) {
            throw new BusinessException(
                    "El código del local ya existe");
        }

        if (request.estado() == EstadoLocal.OCUPADO) {
            throw new BusinessException(
                    "El local debe ocuparse mediante un contrato");
        }

        Local local = new Local();
        asignarDatos(local, request);

        return repository.save(local);
    }

    public Local actualizar(Long id, LocalRequest request) {

        Local local = buscar(id);

        if (!local.getCodigo().equalsIgnoreCase(
                request.codigo().trim())
                && repository.existsByCodigo(
                request.codigo().trim())) {

            throw new BusinessException(
                    "El código del local ya existe");
        }

        if (request.estado() != null
                && request.estado() != local.getEstado()
                && (local.getEstado() == EstadoLocal.OCUPADO
                || request.estado() == EstadoLocal.OCUPADO)) {

            throw new BusinessException(
                    "La ocupación se modifica mediante contratos");
        }

        asignarDatos(local, request);

        return repository.save(local);
    }

    public void eliminar(Long id) {

        Local local = buscar(id);

        if (local.getEstado() == EstadoLocal.OCUPADO) {
            throw new BusinessException(
                    "No se puede eliminar un local ocupado");
        }

        repository.delete(local);
    }

    private void asignarDatos(
            Local local, LocalRequest request) {

        local.setCodigo(request.codigo().trim());
        local.setNombre(request.nombre());
        local.setDireccion(request.direccion());
        local.setDescripcion(request.descripcion());
        local.setAreaM2(request.areaM2());
        local.setPrecioMensual(request.precioMensual());

        if (request.estado() != null) {
            local.setEstado(request.estado());
        }
    }
}
