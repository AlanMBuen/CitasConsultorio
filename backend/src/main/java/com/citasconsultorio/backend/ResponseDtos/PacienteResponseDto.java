package com.citasconsultorio.backend.ResponseDtos;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class PacienteResponseDto {
    private Long id;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String telefono;
    private LocalDate fechaNacimiento;
    private UsuarioResponseDto usuario;
    private List<CitaResponseDto> citas;
}
