package com.cguzman.apps.billar_service.exception;

public class RecursoOcupadoException extends RuntimeException {
    public RecursoOcupadoException(String name) {
        super("El recurso " + name + " ya esta ocupado");
    }
}
