package com.citasconsultorio.backend.Dtos;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CitaDto {

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotNull(message = "La Hora Inicial es obligatoria")
    private LocalTime horaInicio;

    @NotNull(message = "El paciente es obligatorio")
    private Long pacienteId;
    
    @NotNull(message = "El doctor es obligatorio")
    private Long doctorId;
}
