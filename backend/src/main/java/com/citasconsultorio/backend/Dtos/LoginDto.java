package com.citasconsultorio.backend.Dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDto {
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "El email es obligatorio")
    private String password;
}
