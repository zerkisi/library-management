package com.library;

import java.time.LocalDate;

/** Shared fixed dates so no test depends on the system clock. */
public final class TestFixtures {
    public static final LocalDate DAY_0 = LocalDate.of(2026, 1, 1);

    private TestFixtures() {
    }
}
