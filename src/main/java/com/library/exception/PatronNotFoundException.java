package com.library.exception;

/** Thrown when no patron exists with the given id. */
public class PatronNotFoundException extends NotFoundException {
    public PatronNotFoundException(String message) {
        super(message);
    }
}
