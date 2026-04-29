package com.cguzman.apps.billar_service.exception;

public class RecursoNotFoundException extends RuntimeException {
    public RecursoNotFoundException(String elemento, Long id) {
        super("No se encontró el elemento: " + elemento + " con el id: " + id);
    }
}
