package com.example.bst.formatter;

/**
 * Unit tests for the number->words helper used by the time formatter.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NumberToWordsTest {
    @Test
    public void basicNumbers() {
        assertEquals("zero", NumberToWords.toWords(0));
        assertEquals("one", NumberToWords.toWords(1));
        assertEquals("twelve", NumberToWords.toWords(12));
        assertEquals("fifteen", NumberToWords.toWords(15));
        assertEquals("twenty one", NumberToWords.toWords(21));
        assertEquals("thirty", NumberToWords.toWords(30));
        assertEquals("forty five", NumberToWords.toWords(45));
        assertEquals("fifty nine", NumberToWords.toWords(59));
    }
}
