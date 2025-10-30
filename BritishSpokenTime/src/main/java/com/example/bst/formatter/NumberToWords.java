package com.example.bst.formatter;

/**
 * Small utility to convert numbers (0..59) to English words.
 *
 * Used by the `TimeFormatter` to render hour and minute words.
 */
public final class NumberToWords {
    private NumberToWords() {
        // utility
    }

    public static String toWords(int n) {
        String[] small = {
            "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
            "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen",
            "eighteen", "nineteen"
        };
        if (n < 0) {
            throw new IllegalArgumentException("number must be non-negative");
        }
        if (n < 20) {
            return small[n];
        }
        String[] tens = { "", "", "twenty", "thirty", "forty", "fifty" };
        if (n < 60) {
            int t = n / 10;
            int r = n % 10;
            if (r == 0) {
                return tens[t];
            }
            return tens[t] + " " + small[r];
        }
        return Integer.toString(n);
    }
}
