package com.example.bst.speaker;

/**
 * Contract for locale-specific time speakers.
 * Implementations provide `locale()` and `speak(String time)`.
 */
public interface TimeSpeaker {
    String locale();
    String speak(String time);
}
