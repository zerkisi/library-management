package com.library.exception;

/** Thrown when a patron with an unpaid fine tries to borrow. */
public class OutstandingFineException extends LibraryException {
    public OutstandingFineException(String message) {
        super(message);
    }
}
