package com.citasconsultorio.backend.ResponseDtos;

import java.time.LocalTime;

import com.citasconsultorio.backend.Models.Enums.DiasSemanaHorario;

import lombok.Data;

@Data
public class HorarioDoctorResponseDto {
    private Long id;
    private DiasSemanaHorario dia;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private DoctorResponseDto doctor;
}
