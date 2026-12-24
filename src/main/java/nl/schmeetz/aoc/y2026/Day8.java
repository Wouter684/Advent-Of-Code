package nl.schmeetz.aoc.y2026;

import nl.schmeetz.aoc.helpers.Day;
import nl.schmeetz.aoc.helpers.Input;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@SuppressWarnings("unused") // The class is instantiated and called from the Starter.java class
public class Day8 implements Day {

    private static final String SEED = "Seed";
    private static final String PASSWORD_START = "Password start";
    private static final String PASSWORD_LENGTH = "Password length";
    private static final String LINE_SPLIT = ": ";

    private static final long PART_TWO_OFFSET = 100_000_000_000_000L;

    private final String seed;
    private final int passwordStart;
    private final int passwordLength;

    public Day8() {
        final var values = Input.getAsStream()
                .map(line -> line.split(LINE_SPLIT, 2))
                .collect(Collectors.toMap(parts -> parts[0], parts -> parts[1].trim()));

        this.seed = values.get(SEED);
        this.passwordStart = Integer.parseInt(values.get(PASSWORD_START)) - 1;
        this.passwordLength = Integer.parseInt(values.get(PASSWORD_LENGTH));
    }

    @Override
    public String partOne() {
        final var sb = new StringBuilder();

        for (long l = passwordStart; l < passwordStart + passwordLength; l++) {
            sb.append(charAt(l));
        }

        return sb.toString();
    }

    private char charAt(long index) {
        long length = seed.length() - 1;
        long n = 0;

        do {
            length += ++n;
        } while (length < index);

        final var newIndex = n + length - index - 1;

        if (newIndex < seed.length()) {
            return seed.charAt((int) newIndex);
        }

        return charAt(newIndex);
    }

    @Override
    public String partTwo() {
        final var passwordStartSecure = passwordStart + PART_TWO_OFFSET;
        final var sb = new StringBuilder();

        for (long l = passwordStartSecure; l < passwordStartSecure + passwordLength; l++) {
            sb.append(charAt(l));
        }

        return sb.toString();
    }
}
