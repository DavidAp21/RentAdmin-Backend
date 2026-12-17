
package com.rentadmin.controller;

import com.rentadmin.dto.ContratoRequest;
import com.rentadmin.dto.ContratoResponse;
import com.rentadmin.service.ContratoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contratos")
@RequiredArgsConstructor
public class ContratoController {

    private final ContratoService service;

    @GetMapping
    public List<ContratoResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ContratoResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratoResponse registrar(
            @Valid @RequestBody ContratoRequest request) {

        return service.registrar(request);
    }

    @PutMapping("/{id}")
    public ContratoResponse actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ContratoRequest request) {

        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
