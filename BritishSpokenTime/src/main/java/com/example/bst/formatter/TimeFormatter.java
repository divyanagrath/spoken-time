package com.example.bst.formatter;

import com.example.bst.exception.InvalidTimeFormatException;

/**
 * Converts 24-hour HH:MM strings into British spoken English phrases.
 *
 * Registered as a Spring `@Component` so it can be injected where needed.
 */
public class TimeFormatter {
    public String format(String time) {
        if (time == null) {
            throw InvalidTimeFormatException.fromInput(null);
        }
        String t = time.trim();
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("^([01]?\\d|2[0-3]):([0-5]\\d)$").matcher(t);
        if (!m.matches()) {
            throw InvalidTimeFormatException.fromInput(time);
        }
        int h = Integer.parseInt(m.group(1));
        int mm = Integer.parseInt(m.group(2));

        if (h == 0 && mm == 0) {
            return "midnight";
        }
        if (h == 12 && mm == 0) {
            return "noon";
        }

        if (mm == 0) {
            return hourWord(h) + " o'clock";
        }
        if (mm == 15) {
            return "quarter past " + hourWord(h);
        }
        if (mm == 30) {
            return "half past " + hourWord(h);
        }
        if (mm == 45) {
            return "quarter to " + hourWord((h + 1) % 24);
        }

        if (mm < 30) {
            return minuteWord(mm) + " past " + hourWord(h);
        } else {
            return minuteWord(60 - mm) + " to " + hourWord((h + 1) % 24);
        }
    }

    private String hourWord(int h24) {
        int h12 = h24 % 12;
        if (h12 == 0) {
            h12 = 12;
        }
    return NumberToWords.toWords(h12);
    }

    private String minuteWord(int m) {
        if (m == 1) {
            return "one minute";
        }
    return NumberToWords.toWords(m);
    }
    
}
