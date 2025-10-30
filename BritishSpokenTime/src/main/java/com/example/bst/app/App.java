package com.example.bst.app;

/**
 * Application entrypoint and helper methods for speaking times.
 *
 * This class contains a programmatic helper and a main method used by the CLI.
 */
import com.example.bst.formatter.TimeFormatter;
import com.example.bst.formatter.LocaleTimeFormatter;

public class App {
    public static void main(String[] args) {
        if (args != null && args.length > 0) {
            String first = args[0];
            if (first.startsWith("--locale=")) {
                // We intentionally avoid creating Spring contexts from this helper.
                // If a locale is provided, fall back to the default formatter.
                if (args.length > 1) {
                    System.out.println(new TimeFormatter().format(args[1]));
                } else {
                    System.out.println("missing time");
                }
            } else {
                System.out.println(spokenTime(first));
            }
        }
    }

    public static String spokenTime(String time) {
        java.util.Locale locale = java.util.Locale.forLanguageTag("en");
        LocaleTimeFormatter f = com.example.bst.formatter.FormatterFactory.getForLocale(locale);
        // parse time
        String[] parts = time.trim().split(":");
        int h = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        return f.format(h, m);
    }

    public static String spokenTime(String time, java.util.Locale locale) {
        LocaleTimeFormatter f = com.example.bst.formatter.FormatterFactory.getForLocale(locale);
        String[] parts = time.trim().split(":");
        int h = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        return f.format(h, m);
    }
    // We removed the Spring-backed helper to avoid creating contexts in library code.
    // Default behaviour: format using the internal TimeFormatter and let callers use
    // Spring directly if they need DI-managed speakers.
}
