package com.example.bst.app;

public class CliMain {
    /**
     * Minimal CLI that prints the spoken form for a given time.
     * Usage: java -cp <jar> com.example.bst.app.CliMain 13:15 [locale]
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: CliMain <HH:MM> [locale]");
            System.exit(2);
        }
        String time = args[0];
        String localeTag = args.length > 1 ? args[1] : "en";
        java.util.Locale locale = java.util.Locale.forLanguageTag(localeTag);
        System.out.println(App.spokenTime(time, locale));
    }
}
