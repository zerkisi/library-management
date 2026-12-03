package com.library.exception;

/** Thrown when a fine payment amount is not positive or exceeds the balance. */
public class InvalidPaymentException extends LibraryException {
    public InvalidPaymentException(String message) {
        super(message);
    }
}
