package com.example.bst;

/**
 * Facade entrypoint for the library. Provides a convenience static `spokenTime` method.
 */
public class App {
    public static String spokenTime(String time) {
        return new com.example.bst.formatter.TimeFormatter().format(time);
    }

    public static void main(String[] args) {
        com.example.bst.app.App.main(args);
    }
}
