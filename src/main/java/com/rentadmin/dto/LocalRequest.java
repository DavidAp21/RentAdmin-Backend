package com.rentadmin.dto;

import com.rentadmin.enums.EstadoLocal;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record LocalRequest(

        @NotBlank(message = "El código es obligatorio")
        @Size(max = 20)
        String codigo,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100)
        String nombre,

        @NotBlank(message = "La dirección es obligatoria")
        @Size(max = 200)
        String direccion,

        @Size(max = 500)
        String descripcion,

        @NotNull(message = "El área es obligatoria")
        @Positive(message = "El área debe ser mayor a cero")
        @Digits(integer = 8, fraction = 2)
        BigDecimal areaM2,

        @NotNull(message = "El precio es obligatorio")
        @Positive(message = "El precio debe ser mayor a cero")
        @Digits(integer = 8, fraction = 2)
        BigDecimal precioMensual,

        EstadoLocal estado

) {}