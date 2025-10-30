package com.example.bst;

/**
 * Unit tests for `App.spokenTime` covering a variety of inputs.
 */
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @ParameterizedTest
    @ValueSource(strings = { "01:00", "13:00", "11:00" })
    void spokenTime_shouldReturnNonEmpty_forValidHourValues(String input) {
        String result = App.spokenTime(input);
        assertNotNull(result);
        assertFalse(result.isBlank());
    }

    @ParameterizedTest
    @CsvSource({
        "00:00,midnight",
        "12:00,noon",
        "01:00,one o'clock",
        "02:05,five past two",
        "03:10,ten past three",
        "09:30,half past nine",
        "09:45,quarter to ten",
        "00:35,twenty five to one"
    })
    void spokenTime_shouldMatchExpected_forInputs(String input, String expected) {
        assertEquals(expected, App.spokenTime(input));
    }
}
