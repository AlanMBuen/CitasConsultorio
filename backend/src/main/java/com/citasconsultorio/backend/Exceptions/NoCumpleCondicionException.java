package com.citasconsultorio.backend.Exceptions;

public class NoCumpleCondicionException extends RuntimeException {
    public NoCumpleCondicionException (String mensaje){
        super(mensaje);
    }
}
