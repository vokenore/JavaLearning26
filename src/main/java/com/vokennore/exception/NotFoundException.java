package com.vokennore.exception;

public class NotFoundException extends RuntimeException {

    public NotFoundException(Object id) {
        super("Entity with id=" + id + " not found");
    }
}
