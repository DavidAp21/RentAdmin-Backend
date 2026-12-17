
package com.rentadmin.service;

import com.rentadmin.dto.LocalRequest;
import com.rentadmin.entity.Local;
import com.rentadmin.enums.EstadoLocal;
import com.rentadmin.exception.BusinessException;
import com.rentadmin.exception.ResourceNotFoundException;
import com.rentadmin.repository.LocalRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LocalServiceTest {

    @Mock
    private LocalRepository repository;

    @InjectMocks
    private LocalService service;

    private LocalRequest request(EstadoLocal estado) {
        return new LocalRequest(
                "LOC-001",
                "Local comercial",
                "Lima",
                "Local de prueba",
                new BigDecimal("20.00"),
                new BigDecimal("1000.00"),
                estado
        );
    }

    private Local crearLocal() {
        Local local = new Local();
        local.setId(1L);
        local.setCodigo("LOC-001");
        local.setNombre("Local comercial");
        local.setEstado(EstadoLocal.DISPONIBLE);
        return local;
    }

    @Test
    void registrarLocalCorrectamente() {

        when(repository.existsByCodigo("LOC-001"))
                .thenReturn(false);

        when(repository.save(any(Local.class)))
                .thenAnswer(invocation -> {
                    Local local = invocation.getArgument(0);
                    local.setId(1L);
                    return local;
                });

        Local resultado = service.registrar(
                request(EstadoLocal.DISPONIBLE));

        assertEquals(1L, resultado.getId());
        assertEquals("LOC-001", resultado.getCodigo());

        verify(repository).save(any(Local.class));
    }

    @Test
    void rechazarCodigoDuplicado() {

        when(repository.existsByCodigo("LOC-001"))
                .thenReturn(true);

        assertThrows(BusinessException.class,
                () -> service.registrar(
                        request(EstadoLocal.DISPONIBLE)));

        verify(repository, never()).save(any());
    }

    @Test
    void rechazarRegistroDeLocalOcupado() {

        assertThrows(BusinessException.class,
                () -> service.registrar(
                        request(EstadoLocal.OCUPADO)));

        verify(repository, never()).save(any());
    }

    @Test
    void listarLocales() {

        when(repository.findAll())
                .thenReturn(List.of(crearLocal()));

        assertEquals(1, service.listar().size());
    }

    @Test
    void buscarLocalExistente() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(crearLocal()));

        assertEquals(1L, service.buscar(1L).getId());
    }

    @Test
    void buscarLocalInexistente() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.buscar(99L));
    }

    @Test
    void actualizarLocal() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(crearLocal()));

        when(repository.save(any(Local.class)))
                .thenAnswer(i -> i.getArgument(0));

        Local resultado = service.actualizar(
                1L, request(EstadoLocal.MANTENIMIENTO));

        assertEquals(EstadoLocal.MANTENIMIENTO,
                resultado.getEstado());
    }

    @Test
    void eliminarLocalDisponible() {

        Local local = crearLocal();

        when(repository.findById(1L))
                .thenReturn(Optional.of(local));

        service.eliminar(1L);

        verify(repository).delete(local);
    }

    @Test
    void rechazarEliminacionDeLocalOcupado() {

        Local local = crearLocal();
        local.setEstado(EstadoLocal.OCUPADO);

        when(repository.findById(1L))
                .thenReturn(Optional.of(local));

        assertThrows(BusinessException.class,
                () -> service.eliminar(1L));

        verify(repository, never()).delete(any());
    }
}
