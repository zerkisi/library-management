package com.library.model;

import com.library.exception.InvalidItemDataException;
import com.library.model.item.Book;
import com.library.model.item.Dvd;
import com.library.model.item.ItemType;
import com.library.model.item.LibraryItem;
import com.library.model.item.Magazine;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LibraryItemTest {

    @Test
    void book_hasLoanPeriodOf21Days() {
        assertEquals(21, new Book("B1", "Clean Code").getLoanPeriodDays());
    }

    @Test
    void dvd_hasLoanPeriodOf7Days() {
        assertEquals(7, new Dvd("D1", "Inception").getLoanPeriodDays());
    }

    @Test
    void magazine_hasLoanPeriodOf14Days() {
        assertEquals(14, new Magazine("M1", "National Geographic").getLoanPeriodDays());
    }

    @Test
    void eachSubclass_reportsItsOwnType() {
        assertEquals(ItemType.BOOK, new Book("B1", "t").getType());
        assertEquals(ItemType.DVD, new Dvd("D1", "t").getType());
        assertEquals(ItemType.MAGAZINE, new Magazine("M1", "t").getType());
    }

    @Test
    void newItem_isAvailable() {
        assertTrue(new Book("B1", "t").isAvailable());
    }

    @Test
    void markBorrowed_makesItemUnavailable() {
        LibraryItem item = new Book("B1", "t");
        item.markBorrowed();
        assertFalse(item.isAvailable());
    }

    @Test
    void markReturned_makesItemAvailableAgain() {
        LibraryItem item = new Book("B1", "t");
        item.markBorrowed();
        item.markReturned();
        assertTrue(item.isAvailable());
    }

    @Test
    void constructor_throwsInvalidItemData_whenIdIsBlank() {
        assertThrows(InvalidItemDataException.class, () -> new Book(" ", "t"));
    }

    @Test
    void constructor_throwsInvalidItemData_whenTitleIsNull() {
        assertThrows(InvalidItemDataException.class, () -> new Dvd("D1", null));
    }
}
