package com.rentadmin.dto;

import java.math.BigDecimal;

public record DashboardResponse(
        long totalLocales,
        long localesDisponibles,
        long localesOcupados,
        long localesMantenimiento,
        long totalInquilinos,
        long contratosActivos,
        long pagosPendientes,
        long pagosVencidos,
        long pagosRealizados,
        BigDecimal ingresosDelMes,
        BigDecimal montoPendiente
) {}