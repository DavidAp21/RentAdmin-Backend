
package com.rentadmin.controller;

import com.rentadmin.dto.LocalRequest;
import com.rentadmin.entity.Local;
import com.rentadmin.service.LocalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locales")
@RequiredArgsConstructor
public class LocalController {

    private final LocalService service;

    @GetMapping
    public List<Local> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Local buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Local registrar(
            @Valid @RequestBody LocalRequest request) {

        return service.registrar(request);
    }

    @PutMapping("/{id}")
    public Local actualizar(
            @PathVariable Long id,
            @Valid @RequestBody LocalRequest request) {

        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
