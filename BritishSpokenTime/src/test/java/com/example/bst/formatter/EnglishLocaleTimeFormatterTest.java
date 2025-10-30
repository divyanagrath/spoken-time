package com.example.bst.formatter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    /**
     * Tests for the EnglishLocaleTimeFormatter which adapts the TimeFormatter to the strategy interface.
     */
public class EnglishLocaleTimeFormatterTest {
    @Test
    public void formatsQuarterPast() {
        LocaleTimeFormatter f = new EnglishLocaleTimeFormatter();
        assertEquals("quarter past one", f.format(13, 15));
    }

    @Test
    public void formatsHalfPast() {
        LocaleTimeFormatter f = new EnglishLocaleTimeFormatter();
        assertEquals("half past one", f.format(13, 30));
    }
}
