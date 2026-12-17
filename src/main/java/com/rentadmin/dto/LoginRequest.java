package com.rentadmin.dto;

import jakarta.validation.constraints.*;

public record LoginRequest(

        @NotBlank(message = "El usuario es obligatorio")
        @Size(max = 50)
        String username,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(max = 72)
        String password

) {}