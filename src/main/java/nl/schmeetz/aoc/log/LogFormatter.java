package nl.schmeetz.aoc.log;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;

public class LogFormatter extends Formatter {

    private static final String RESET = "\u001B[0m";
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS");

    private final boolean showTime = flag("log.time");
    private final boolean showLevel = flag("log.showLevel");

    private static boolean flag(String name) {
        return Boolean.parseBoolean(System.getProperty(name, "true"));
    }

    @Override
    public String format(final LogRecord logRecord) {
        final var logLine = new StringBuilder();

        if (showTime)
            addTime(logRecord.getInstant(), logLine);
        if (showLevel)
            addLevel(logRecord.getLevel(), logLine);

        logLine.append(formatMessage(logRecord)); // fills in {0}, {1}, ...

        if (logRecord.getThrown() != null)
            addException(logRecord.getThrown(), logLine);

        final var text = color(logRecord.getLevel()) + logLine + RESET;
        return text + System.lineSeparator();
    }

    private void addTime(final Instant instant, final StringBuilder logLine) {
        final var formattedTime = TIME.format(LocalDateTime.ofInstant(instant, ZoneId.systemDefault()));

        logLine.append('[')
                .append(formattedTime)
                .append(']');
    }

    private void addLevel(final Level level, final StringBuilder logLine) {
        logLine.append(" ").append(level.getName()).append(": ");
    }

    private void addException(final Throwable throwable, final StringBuilder logLine) {
        final var trace = new StringWriter();
        throwable.printStackTrace(new PrintWriter(trace));
        logLine.append(System.lineSeparator()).append(trace.toString().stripTrailing());
    }

    private String color(final Level level) {
        int value = level.intValue();
        if (value >= Level.SEVERE.intValue()) return "\u001B[31m";  // red
        if (value >= Level.WARNING.intValue()) return "\u001B[33m"; // yellow
        if (value >= Level.INFO.intValue()) return "\u001B[37m";    // white
        if (value >= Level.FINE.intValue()) return "\u001B[32m";    // green
        if (value >= Level.FINER.intValue()) return "\u001B[36m";   // cyan
        return "\u001B[37m";                                        // white
    }
}
