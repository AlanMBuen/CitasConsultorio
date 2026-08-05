package com.citasconsultorio.backend.ResponseDtos;

import java.util.List;

import lombok.Data;

@Data
public class DoctorResponseDto {
    private Long id;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String especialidad;
    private String telefono;
    private UsuarioResponseDto usuario;
    private List<HorarioDoctorResponseDto> horariosdoctor;
    private List<CitaResponseDto> citas;

}
