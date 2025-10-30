package com.example.bst.formatter;

/**
 * Strategy interface: format hour/minute to locale-specific spoken phrase.
 */
public interface LocaleTimeFormatter {
    /**
     * Return the language tag this formatter supports (e.g. "en", "fr").
     */
    String languageTag();

    String format(int hour24, int minute);
}
