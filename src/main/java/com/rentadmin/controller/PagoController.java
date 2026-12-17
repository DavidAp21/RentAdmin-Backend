
package com.rentadmin.controller;

import com.rentadmin.dto.PagoRequest;
import com.rentadmin.dto.PagoResponse;
import com.rentadmin.service.PagoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final PagoService service;

    @GetMapping
    public List<PagoResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public PagoResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PagoResponse registrar(
            @Valid @RequestBody PagoRequest request) {

        return service.registrar(request);
    }

    @PutMapping("/{id}")
    public PagoResponse actualizar(
            @PathVariable Long id,
            @Valid @RequestBody PagoRequest request) {

        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
