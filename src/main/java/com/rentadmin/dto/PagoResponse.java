package com.rentadmin.dto;

import com.rentadmin.enums.EstadoPago;
import com.rentadmin.enums.MetodoPago;
import java.math.BigDecimal;
import java.time.LocalDate;

public record PagoResponse(
        Long id,
        Long contratoId,
        String nombreLocal,
        String nombreInquilino,
        LocalDate fechaVencimiento,
        LocalDate fechaPago,
        BigDecimal monto,
        MetodoPago metodoPago,
        EstadoPago estado,
        String observaciones
) {}