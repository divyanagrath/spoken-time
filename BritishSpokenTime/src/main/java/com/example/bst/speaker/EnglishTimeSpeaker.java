package com.example.bst.speaker;

/**
 * English implementation of `TimeSpeaker`. Delegates to a `LocaleTimeFormatter`.
 */
import com.example.bst.formatter.LocaleTimeFormatter;
import com.example.bst.formatter.FormatterFactory;

public class EnglishTimeSpeaker implements TimeSpeaker {

    @Override
    public String locale() { return "en"; }

    @Override
    public String speak(String time) {
        // parse time string and ask the factory for the locale formatter
        String[] parts = time.trim().split(":");
        int h = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        LocaleTimeFormatter formatter = FormatterFactory.getForLocale(java.util.Locale.forLanguageTag("en"));
        return formatter.format(h, m);
    }
}
