package com.coliber.coliber_api.dto;

import jakarta.validation.constraints.Size;

public record AdministradorActualizacionRequest(
        @Size(max = 100, message = "El cargo no puede superar 100 caracteres")
        String cargo
) {
}
