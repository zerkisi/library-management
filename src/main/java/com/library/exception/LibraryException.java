package com.library.exception;

/**
 * Base exception for every rule violation in the library domain.
 * Unchecked: these are business-rule violations the caller usually cannot recover from
 * locally, so we do not force try/catch blocks on every call site.
 */
public class LibraryException extends RuntimeException {
    public LibraryException(String message) {
        super(message);
    }
}
