package com.gestion.exception;

// Esta es una propia excepción propia para capturar errores específicos del negocio
public class GestionException extends Exception {
    public GestionException(String message) {
        super(message);
    }
}