package com.citasconsultorio.backend.Exceptions;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
    private LocalDateTime fecha;
    private int status;
    private String mensaje;
    private String detalle;
}
