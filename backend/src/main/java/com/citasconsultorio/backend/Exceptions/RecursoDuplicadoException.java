package com.citasconsultorio.backend.Exceptions;

public class RecursoDuplicadoException extends RuntimeException {
    public RecursoDuplicadoException (String mensaje){
        super(mensaje);
    }
}
