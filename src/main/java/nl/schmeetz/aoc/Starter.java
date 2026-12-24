package nl.schmeetz.aoc;

import nl.schmeetz.aoc.helpers.Day;
import nl.schmeetz.aoc.helpers.Metadata;
import nl.schmeetz.aoc.helpers.Part;
import nl.schmeetz.aoc.helpers.Print;

public class Starter {

    static void main(final String... args) {
        Metadata.IS_EXAMPLE = Boolean.parseBoolean(args[0]);
        Metadata.DAY = Integer.parseInt(args[1]);
        Metadata.YEAR = Integer.parseInt(args[2]);

        final var part = Part.parse(args[3]);

        try {
            Print.startDay(part);
            getDay().run(part);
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
