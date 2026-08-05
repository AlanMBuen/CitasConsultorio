package com.citasconsultorio.backend.Dtos;

import java.time.LocalTime;

import com.citasconsultorio.backend.Models.Enums.DiasSemanaHorario;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class HorarioDoctorDto {

    @NotNull(message = "El dia es obligatorio")
    private DiasSemanaHorario dia;

    @NotNull(message = "La Hora Inicial es obligatoria")
    private LocalTime horaInicio;

    @NotNull(message = "La Hora Final es obligatoria")
    private LocalTime horaFin;
    
    @NotNull(message = "El doctor es obligatorio")
    private Long doctorId;
}
