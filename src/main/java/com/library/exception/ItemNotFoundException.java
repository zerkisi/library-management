package com.library.exception;

/** Thrown when no item exists with the given id. */
public class ItemNotFoundException extends NotFoundException {
    public ItemNotFoundException(String message) {
        super(message);
    }
}
