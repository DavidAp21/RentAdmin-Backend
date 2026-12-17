
package com.rentadmin.repository;

import com.rentadmin.entity.Local;
import com.rentadmin.enums.EstadoLocal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class LocalRepositoryTest {

    @Autowired
    private LocalRepository repository;

    private Local crearLocal() {
        Local local = new Local();
        local.setCodigo("TEST-001");
        local.setNombre("Local de prueba");
        local.setDireccion("Lima");
        local.setDescripcion("Local comercial");
        local.setAreaM2(new BigDecimal("20.00"));
        local.setPrecioMensual(new BigDecimal("1000.00"));
        local.setEstado(EstadoLocal.DISPONIBLE);
        return local;
    }

    @Test
    void insertarLocal() {
        Local guardado = repository.saveAndFlush(crearLocal());

        assertNotNull(guardado.getId());
        assertTrue(repository.existsByCodigo("TEST-001"));
    }

    @Test
    void listarLocales() {
        repository.saveAndFlush(crearLocal());

        assertFalse(repository.findAll().isEmpty());
        assertEquals(1,
                repository.findByEstado(
                        EstadoLocal.DISPONIBLE).size());
    }

    @Test
    void actualizarLocal() {
        Local local = repository.saveAndFlush(crearLocal());

        local.setPrecioMensual(new BigDecimal("1200.00"));
        repository.saveAndFlush(local);

        Local actualizado = repository
                .findById(local.getId()).orElseThrow();

        assertEquals(0, new BigDecimal("1200.00")
                .compareTo(actualizado.getPrecioMensual()));
    }

    @Test
    void eliminarLocal() {
        Local local = repository.saveAndFlush(crearLocal());

        repository.delete(local);
        repository.flush();

        assertFalse(repository.existsById(local.getId()));
    }
}
