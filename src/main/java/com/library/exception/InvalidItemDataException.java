package com.library.exception;

/** Thrown when an item or patron is created with missing or invalid data. */
public class InvalidItemDataException extends LibraryException {
    public InvalidItemDataException(String message) {
        super(message);
    }
}
