package com.library.model.item;

import com.library.exception.InvalidItemDataException;

/**
 * An item that can be lent. Each subclass decides its own loan period,
 * so adding a new item type never changes existing code (Open/Closed).
 */
public abstract class LibraryItem {
    private final String id;
    private final String title;
    private boolean available = true;

    protected LibraryItem(String id, String title) {
        if (id == null || id.isBlank()) {
            throw new InvalidItemDataException("Item id must not be empty");
        }
        if (title == null || title.isBlank()) {
            throw new InvalidItemDataException("Item title must not be empty");
        }
        this.id = id;
        this.title = title;
    }

    /** Number of days the item may be kept before it is overdue. */
    public abstract int getLoanPeriodDays();

    public abstract ItemType getType();

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void markBorrowed() {
        this.available = false;
    }

    public void markReturned() {
        this.available = true;
    }
}
