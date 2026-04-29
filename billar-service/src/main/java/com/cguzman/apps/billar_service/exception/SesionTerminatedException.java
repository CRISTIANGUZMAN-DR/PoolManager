package com.cguzman.apps.billar_service.exception;

public class SesionTerminatedException extends RuntimeException {
    public SesionTerminatedException(Long id) {
            super("La sesion " + id + " ya fue terminada");
    }
}
