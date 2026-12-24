package nl.schmeetz.aoc.log;

import java.util.logging.Level;

@SuppressWarnings("java:S9436") // Using the javaLogger when APP_LOGGER is available
public final class Logger<T> {

    // Keep a reference, or the configured logger can be garbage collected
    private static final java.util.logging.Logger APP_LOGGER =
            java.util.logging.Logger.getLogger("nl.schmeetz");

    private final java.util.logging.Logger javaLogger;

    public static <T> Logger<T> getLogger(final Class<T> clazz) {
        return new Logger<>(clazz);
    }

    static {
        configure();
    }

    private static void configure() {
        final var level = Level.parse(System.getProperty("log.level", "INFO").toUpperCase());

        APP_LOGGER.setLevel(Level.FINEST);
        for (final var handler : java.util.logging.Logger.getLogger("").getHandlers()) {
            handler.setLevel(level);
            handler.setFormatter(new LogFormatter());
        }
    }

    private Logger(final Class<T> clazz) {
        this.javaLogger = java.util.logging.Logger.getLogger(clazz.getName());
    }

    public void info(final String message, final Object... params) {
        javaLogger.log(Level.INFO, message, params);
    }

    public void debug(final String message, final Object... params) {
        javaLogger.log(Level.FINE, message, params);
    }

    public void trivial(final String message, final Object... params) {
        javaLogger.log(Level.FINER, message, params);
    }
}
