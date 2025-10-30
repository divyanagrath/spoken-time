# BritishSpokenTime

Lightweight Java library + example that converts a 24-hour time (HH:MM) into a British spoken phrase.

Examples:

- `12:00` -> "midday"
- `00:00` -> "midnight"
- `13:15` -> "quarter past one"

Core points

- Targets Java 21 (see `pom.xml`).
- Build with Maven; a Maven wrapper (`mvnw`) is included so you don't need a system Maven install.
- Locale extensibility is implemented via the `com.example.bst.speaker.TimeSpeaker` strategy. Project ships with `en` and `fr` speakers.

Quick start
# BritishSpokenTime

Lightweight Java library that converts a 24-hour time (HH:MM) into a British spoken phrase.

Examples:

- `12:00` -> "noon"
- `00:00` -> "midnight"
- `13:15` -> "quarter past one"

Core points

- Targets Java 21 (see `pom.xml`).
- Build with Maven; a Maven wrapper (`mvnw`) is included.
- Locale extensibility is implemented via a Strategy (`LocaleTimeFormatter`) and a ServiceLoader-backed factory (`FormatterFactory`).

Quick start

Prerequisites:

- JDK 21+ installed and JAVA_HOME set or on PATH.

Build and run tests (use the wrapper):

```bash
# from project root
./mvnw clean test
```

Package and run the jar:

```bash
./mvnw package
java -jar target/british-spoken-time-0.1.0.jar
```

CLI usage

The project includes a small CLI entrypoint `com.example.bst.app.CliMain`.

```bash
# prints spoken form of time for default locale 'en'
java -cp target/british-spoken-time-0.1.0.jar com.example.bst.app.CliMain 13:15

# specify locale (e.g. 'fr')
java -cp target/british-spoken-time-0.1.0.jar com.example.bst.app.CliMain 12:00 fr
```

Programmatic API

Quick programmatic usage (static helper kept for convenience):

```java
String spoken = com.example.bst.app.App.spokenTime("13:15");
// -> "quarter past one"
```

ServiceLoader-based formatters

To add a new locale formatter:

1. Implement `com.example.bst.formatter.LocaleTimeFormatter` and return the language tag from `languageTag()` (e.g. `"fr"`).
2. Add the implementation's fully-qualified class name to:

	`src/main/resources/META-INF/services/com.example.bst.formatter.LocaleTimeFormatter`

Example service file content (project already includes English):

```
com.example.bst.formatter.EnglishLocaleTimeFormatter
```

The `FormatterFactory` discovers providers with `ServiceLoader` at startup and uses the provider `languageTag()` values as keys. The factory falls back to the built-in English formatter if none is available for a requested locale.

Contributing

- Run tests before opening PRs: `./mvnw clean test`.
- Add unit tests for new formatters and update `META-INF/services` accordingly.

License

This project is provided as-is.
