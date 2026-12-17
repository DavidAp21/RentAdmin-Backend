package com.rentadmin.dto;

import jakarta.validation.constraints.*;

public record InquilinoRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 150)
        String nombreCompleto,

        @NotBlank(message = "El tipo de documento es obligatorio")
        @Pattern(regexp = "DNI|RUC|CE",
                message = "Debe ingresar DNI, RUC o CE")
        String tipoDocumento,

        @NotBlank(message = "El documento es obligatorio")
        @Size(max = 20)
        String numeroDocumento,

        @NotBlank(message = "El teléfono es obligatorio")
        @Size(max = 20)
        String telefono,

        @Email(message = "El correo no es válido")
        @Size(max = 100)
        String correo,

        @Size(max = 200)
        String direccion,

        Boolean activo

) {}