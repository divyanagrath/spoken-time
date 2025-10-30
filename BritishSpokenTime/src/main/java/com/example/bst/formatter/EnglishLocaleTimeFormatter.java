package com.example.bst.formatter;

/**
 * English locale formatter delegating to `TimeFormatter` for the existing English rules.
 */
public class EnglishLocaleTimeFormatter implements LocaleTimeFormatter {
    private final TimeFormatter delegate;

    public EnglishLocaleTimeFormatter(TimeFormatter delegate) {
        this.delegate = delegate;
    }

    // No-arg constructor for non-Spring instantiation (used by factory fallback)
    public EnglishLocaleTimeFormatter() {
        this(new TimeFormatter());
    }

    @Override
    public String languageTag() {
        return "en";
    }

    @Override
    public String format(int hour24, int minute) {
        // TimeFormatter expects an HH:MM string
        String s = String.format("%02d:%02d", hour24, minute);
        return delegate.format(s);
    }
}
