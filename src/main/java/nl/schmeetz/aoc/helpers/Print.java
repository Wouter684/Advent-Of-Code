package nl.schmeetz.aoc.helpers;

import nl.schmeetz.aoc.log.Logger;

public final class Print {

    private static final String LINE = "=====================================";

    private static final Logger<Print> LOG = Logger.getLogger(Print.class);

    private Print() {
        // Static class
    }

    public static void startDay(final Part part) {
        LOG.trivial(LINE);
        LOG.info("Running part {0} of day {1}", part, Metadata.DAY);
        LOG.trivial(LINE);
    }

    public static void result(final Object result, final Part part) {
        LOG.info("Part {0} result: {1}", part, getStringOrNoResult(result));
        LOG.trivial(LINE);
    }

    private static String getStringOrNoResult(final Object result) {
        return result == null ? "No result!" : result.toString();
    }

}
