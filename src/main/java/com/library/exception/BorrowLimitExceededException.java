package com.library.exception;

/** Thrown when a patron already has the maximum number of active loans. */
public class BorrowLimitExceededException extends LibraryException {
    public BorrowLimitExceededException(String message) {
        super(message);
    }
}
