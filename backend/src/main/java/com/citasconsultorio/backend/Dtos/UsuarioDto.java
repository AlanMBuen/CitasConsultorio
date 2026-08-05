package com.citasconsultorio.backend.Dtos;

import com.citasconsultorio.backend.Models.Enums.RolUsuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UsuarioDto {

    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "El password es obligatorio")
    private String password;

    @NotNull(message = "El rol es obligatorio")
    private RolUsuario rol;

    private boolean verificado = false;

    private Long pacienteId;

    private Long doctorId;
}
