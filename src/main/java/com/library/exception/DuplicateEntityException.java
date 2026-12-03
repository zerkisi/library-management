package com.library.exception;

/** Thrown when an item or patron with the same id is already registered. */
public class DuplicateEntityException extends LibraryException {
    public DuplicateEntityException(String message) {
        super(message);
    }
}
