package com.cguzman.apps.billar_service.exception;

public class RecursoNotFoundStringException extends RuntimeException {
    public RecursoNotFoundStringException(String elemento, String valor) {
        super("No se encontró el elemento: " + elemento + " con el valor: " + valor);
    }
}
