package com.citasconsultorio.backend.Exceptions;

public class AccesoDenegadoException extends RuntimeException{
    public AccesoDenegadoException (String mensaje){
        super(mensaje);
    }
}
