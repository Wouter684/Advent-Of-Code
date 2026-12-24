package nl.schmeetz.aoc.helpers;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import nl.schmeetz.aoc.log.Logger;

public abstract class Day {

    protected static final Logger<Day> LOG = Logger.getLogger(Day.class);

    private Instant startTime;

    public final void run(final Part part) {
        startTime = Instant.now();
        switch (part) {
            case Part.FULL -> fullDay();
            case Part.ONE -> Print.result(partOne(), part);
            case Part.TWO -> Print.result(partTwo(), part);
            default -> throw new IllegalArgumentException("No more than two parts per day!");
        }

        LOG.info("Finished in {0} milliseconds", ChronoUnit.MILLIS.between(startTime, Instant.now()));
        LOG.trivial(Print.LINE);
    }

    protected void fullDay() {
        Print.result(partOne(), Part.ONE);

        LOG.info("Finished in {0} milliseconds", ChronoUnit.MILLIS.between(startTime, Instant.now()));
        LOG.trivial(Print.LINE);
        startTime = Instant.now();

        Print.result(partTwo(), Part.TWO);
    }

    protected abstract Object partOne();

    protected abstract Object partTwo();

}
