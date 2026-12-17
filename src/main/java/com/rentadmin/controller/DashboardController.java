package com.rentadmin.controller;

import com.rentadmin.dto.DashboardResponse;
import com.rentadmin.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping
    public DashboardResponse resumen() {
        return service.resumen();
    }
}