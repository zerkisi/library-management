package com.library.exception;

/** Thrown when no loan exists with the given id. */
public class LoanNotFoundException extends NotFoundException {
    public LoanNotFoundException(String message) {
        super(message);
    }
}
