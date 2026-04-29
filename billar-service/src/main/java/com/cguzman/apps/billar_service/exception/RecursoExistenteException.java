package com.cguzman.apps.billar_service.exception;

public class RecursoExistenteException extends RuntimeException {
    public RecursoExistenteException(String recurso) {

      super("El recurso: " + recurso + " ya existe!");
    }
}
