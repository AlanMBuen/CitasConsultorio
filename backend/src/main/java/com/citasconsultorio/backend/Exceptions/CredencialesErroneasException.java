package com.citasconsultorio.backend.Exceptions;

public class CredencialesErroneasException extends RuntimeException {
    public CredencialesErroneasException (String mensaje){
        super(mensaje);
    }
}
