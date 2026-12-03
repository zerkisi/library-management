package com.library.exception;

/** Thrown when an item is already on loan. */
public class ItemNotAvailableException extends LibraryException {
    public ItemNotAvailableException(String message) {
        super(message);
    }
}
