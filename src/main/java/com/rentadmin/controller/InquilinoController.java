
package com.rentadmin.controller;

import com.rentadmin.dto.InquilinoRequest;
import com.rentadmin.entity.Inquilino;
import com.rentadmin.service.InquilinoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inquilinos")
@RequiredArgsConstructor
public class InquilinoController {

    private final InquilinoService service;

    @GetMapping
    public List<Inquilino> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Inquilino buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Inquilino registrar(
            @Valid @RequestBody InquilinoRequest request) {

        return service.registrar(request);
    }

    @PutMapping("/{id}")
    public Inquilino actualizar(
            @PathVariable Long id,
            @Valid @RequestBody InquilinoRequest request) {

        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
