package com.example.bst.speaker;

import java.util.Locale;
import java.util.Map;

/**
 * Encapsulates selection logic for `TimeSpeaker` instances by locale key.
 *
 * Provides a simple fallback to English when the requested locale is not present.
 */
public class SpeakerSelector {
    private final Map<String, TimeSpeaker> speakers;

    public SpeakerSelector(Map<String, TimeSpeaker> speakers) {
        this.speakers = speakers;
    }

    public TimeSpeaker select(Locale locale) {
        if (locale == null) {
            locale = Locale.forLanguageTag("en");
        }
        String key = locale.getLanguage();
        return speakers.getOrDefault(key, speakers.get("en"));
    }
}
