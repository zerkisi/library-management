package com.library.exception;

/** Thrown when a date is missing or earlier than the loan's borrow date. */
public class InvalidDateException extends LibraryException {
    public InvalidDateException(String message) {
        super(message);
    }
}
