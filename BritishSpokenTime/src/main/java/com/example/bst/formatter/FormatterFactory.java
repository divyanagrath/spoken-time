package com.example.bst.formatter;

import java.util.Locale;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Simple factory for locale-specific LocaleTimeFormatter strategies.
 * The factory discovers implementations via Java's ServiceLoader. To add a
 * new formatter implement `LocaleTimeFormatter` and add its fully-qualified
 * class name to:
 *
 * src/main/resources/META-INF/services/com.example.bst.formatter.LocaleTimeFormatter
 */
public final class FormatterFactory {
    private static final Map<String, LocaleTimeFormatter> REGISTRY = new ConcurrentHashMap<>();

    private FormatterFactory() {}

    // Manual registration removed: discovery is performed by ServiceLoader.

    static {
        // Discover implementations via ServiceLoader and register them by their language tag.
        ServiceLoader<LocaleTimeFormatter> loader = ServiceLoader.load(LocaleTimeFormatter.class);
        for (LocaleTimeFormatter provider : loader) {
            try {
                String tag = provider.languageTag();
                if (tag != null && !tag.isBlank()) {
                    REGISTRY.putIfAbsent(tag.toLowerCase(Locale.ROOT), provider);
                }
            } catch (Throwable ignored) {
                // ignore faulty providers
            }
        }
        // Ensure English fallback
        REGISTRY.putIfAbsent("en", new EnglishLocaleTimeFormatter(new TimeFormatter()));
    }

    public static LocaleTimeFormatter getForLocale(Locale locale) {
        if (locale == null) locale = Locale.forLanguageTag("en");
        String tag = locale.getLanguage();
        LocaleTimeFormatter f = REGISTRY.get(tag.toLowerCase(Locale.ROOT));
        if (f != null) return f;
        // fallback to English
        return REGISTRY.getOrDefault("en", new EnglishLocaleTimeFormatter(new TimeFormatter()));
    }
}
