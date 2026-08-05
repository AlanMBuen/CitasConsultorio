package com.citasconsultorio.backend.ResponseDtos;

import com.citasconsultorio.backend.Models.Enums.RolUsuario;

import lombok.Data;

@Data
public class UsuarioResponseDto {
    private Long id;
    private String email;
    private RolUsuario rol;
    private boolean verificado;
    private PacienteResponseDto paciente;
    private DoctorResponseDto doctor;
}
