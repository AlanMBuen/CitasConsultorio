package com.citasconsultorio.backend.Dtos;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DoctorDto {
    
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener de 2 a 100 caracteres")
    private String nombre;

    @NotBlank(message = "El apellido paterno es obligatorio")
    @Size(min = 2, max = 100, message = "El apellido paterno no debe tener mas de 100 caracteres")
    private String apellidoPaterno;

    @Size(min = 2, max = 100, message = "El apellido materno no debe tener mas de 100 caracteres")
    private String apellidoMaterno;
    
    @NotBlank(message = "La especialidad es obligatoria")
    @Size(max = 100, message = "La especialidad no debe tener mas de 100 caracteres")
    private String especialidad;

    @NotBlank(message = "El telefono es obligatoria")
    @Size(max = 16, message = "El telefono no debe tener mas de 16 caracteres")
    private String telefono;

    @NotNull(message = "El usuario es obligatorio")
    private Long usuarioId;

    private List<Long> horariosdoctorId;

    private List<Long> citasId;
}
