package com.library.exception;

/** Base for lookups that find nothing. */
public abstract class NotFoundException extends LibraryException {
    protected NotFoundException(String message) {
        super(message);
    }
}
