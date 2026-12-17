package com.rentadmin.dto;

import com.rentadmin.enums.EstadoContrato;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratoRequest(

        @NotNull @Positive
        Long localId,

        @NotNull @Positive
        Long inquilinoId,

        @NotNull
        LocalDate fechaInicio,

        @NotNull
        LocalDate fechaFin,

        @NotNull @Positive
        @Digits(integer = 8, fraction = 2)
        BigDecimal montoMensual,

        @NotNull @PositiveOrZero
        @Digits(integer = 8, fraction = 2)
        BigDecimal garantia,

        EstadoContrato estado,

        @Size(max = 500)
        String observaciones

) {}