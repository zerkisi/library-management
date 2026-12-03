package com.library.exception;

/** Thrown when a loan that was already returned is returned again. */
public class LoanAlreadyReturnedException extends LibraryException {
    public LoanAlreadyReturnedException(String message) {
        super(message);
    }
}
