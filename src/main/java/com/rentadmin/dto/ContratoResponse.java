package com.rentadmin.dto;

import com.rentadmin.enums.EstadoContrato;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratoResponse(
        Long id,
        Long localId,
        String nombreLocal,
        Long inquilinoId,
        String nombreInquilino,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        BigDecimal montoMensual,
        BigDecimal garantia,
        EstadoContrato estado,
        String observaciones
) {}