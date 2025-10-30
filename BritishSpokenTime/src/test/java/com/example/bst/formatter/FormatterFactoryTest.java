package com.example.bst.formatter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FormatterFactoryTest {

    @Test
    void enLookupReturnsEnglishFormatter() {
        LocaleTimeFormatter f = FormatterFactory.getForLocale(java.util.Locale.forLanguageTag("en"));
        assertNotNull(f, "formatter for en should not be null");
        String spoken = f.format(13, 15);
        assertTrue(spoken.contains("quarter") || spoken.contains("past"), "expected english-style output");
    }

    @Test
    void unknownLocaleFallsBackToEnglish() {
        LocaleTimeFormatter f = FormatterFactory.getForLocale(java.util.Locale.forLanguageTag("xx"));
        assertNotNull(f, "fallback formatter should not be null");
        String spoken = f.format(0, 0);
        assertEquals("midnight", spoken);
    }
}
