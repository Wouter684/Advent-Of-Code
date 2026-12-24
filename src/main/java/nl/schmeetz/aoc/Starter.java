package nl.schmeetz.aoc;

import nl.schmeetz.aoc.helpers.Day;
import nl.schmeetz.aoc.helpers.Metadata;
import nl.schmeetz.aoc.helpers.ConsolePrinter;

public class Starter {

    static void main(final String... args) {
        Metadata.IS_EXAMPLE = Boolean.parseBoolean(args[0]);
        Metadata.DAY = Integer.parseInt(args[1]);
        Metadata.YEAR = Integer.parseInt(args[2]);

        final var part = Integer.parseInt(args[3]);

        try {
            ConsolePrinter.printDayStart(part);


            switch (part) {
                case 0 -> getDay().fullDay();
                case 1 -> ConsolePrinter.printPartOne(getDay().partOne());
                case 2 -> ConsolePrinter.printPartTwo(getDay().partTwo());
                default -> throw new IllegalArgumentException("No more than two parts per day!");
            }
        } catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static Day getDay() {
        try {
            return (Day) Class.forName("nl.schmeetz.aoc.y%d.Day%d".formatted(Metadata.YEAR, Metadata.DAY))
                    .getConstructor()
                    .newInstance();
        } catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
}
