package com.example.bst.exception;

/**
 * Unchecked exception thrown when a time string cannot be parsed or is invalid.
 *
 * Helper factory `fromInput` creates a descriptive message for the provided input.
 */
public class InvalidTimeFormatException extends RuntimeException {
    public InvalidTimeFormatException() {
        super("invalid time format");
    }

    public InvalidTimeFormatException(String message) {
        super(message);
    }

    public InvalidTimeFormatException(String message, Throwable cause) {
        super(message, cause);
    }

    public InvalidTimeFormatException(Throwable cause) {
        super("invalid time format", cause);
    }

    public static InvalidTimeFormatException fromInput(String input) {
        String msg = (input == null) ? "invalid time: null" : "invalid time: " + input;
        return new InvalidTimeFormatException(msg);
    }
}
