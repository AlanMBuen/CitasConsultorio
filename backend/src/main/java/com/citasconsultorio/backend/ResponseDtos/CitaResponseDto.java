package com.citasconsultorio.backend.ResponseDtos;

import java.time.LocalDate;
import java.time.LocalTime;

import com.citasconsultorio.backend.Models.Enums.EstadoCita;

import lombok.Data;

@Data
public class CitaResponseDto {
    private Long id;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private EstadoCita estado;
    private PacienteResponseDto paciente;
    private DoctorResponseDto doctor;
}
