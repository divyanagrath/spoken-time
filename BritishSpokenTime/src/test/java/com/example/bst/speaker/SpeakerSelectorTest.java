package com.example.bst.speaker;

/**
 * Tests for the simple SpeakerSelector used by the SpringTimeSpeakerService.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Map;
import java.util.Locale;

public class SpeakerSelectorTest {
    @Test
    public void selectsByLocale() {
        TimeSpeaker en = new TimeSpeaker() {
            public String locale() { return "en"; }
            public String speak(String time) { return "en:"+time; }
        };
        Map<String, TimeSpeaker> m = Map.of("en", en);
        SpeakerSelector sel = new SpeakerSelector(m);
        assertEquals(en, sel.select(Locale.forLanguageTag("en")));
        assertEquals(en, sel.select(null));
    }
}
