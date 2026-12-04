package com.library.model.item;

public class Magazine extends LibraryItem {
    public static final int LOAN_PERIOD_DAYS = 14;

    public Magazine(String id, String title) {
        super(id, title);
    }

    @Override
    public int getLoanPeriodDays() {
        return LOAN_PERIOD_DAYS;
    }

    @Override
    public ItemType getType() {
        return ItemType.MAGAZINE;
    }
}
