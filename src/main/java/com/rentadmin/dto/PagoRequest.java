package com.rentadmin.dto;

import com.rentadmin.enums.MetodoPago;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record PagoRequest(

        @NotNull @Positive
        Long contratoId,

        @NotNull
        LocalDate fechaVencimiento,

        @PastOrPresent
        LocalDate fechaPago,

        @NotNull @Positive
        @Digits(integer = 8, fraction = 2)
        BigDecimal monto,

        MetodoPago metodoPago,

        @Size(max = 500)
        String observaciones

) {}