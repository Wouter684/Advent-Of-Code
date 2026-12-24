package nl.schmeetz.aoc.y2026;

import nl.schmeetz.aoc.helpers.Day;
import nl.schmeetz.aoc.helpers.Input;

import java.util.stream.IntStream;

@SuppressWarnings("unused") // The class is instantiated and called from the Starter.java class
public class Day2 implements Day {

    private static final String COLORS = "roygbv";
    private static final int CYCLE = COLORS.length();

    private static final String REVERSE_COLOR_ORDER = "rvbgyo";

    @Override
    public Object partOne() {
        final String program = "r" + Input.getAsString();

        return IntStream.range(1, program.length())
                .map(i -> distance(program.charAt(i - 1), program.charAt(i)))
                .mapToLong(i -> (long) i)
                .sum();
    }

    private int distance(final char from, final char to) {
        return Math.floorMod(COLORS.indexOf(to) - COLORS.indexOf(from) - 1, CYCLE) + 1;
    }

    @Override
    public Object partTwo() {
        final var input = Input.getAsString();

        return input.length() * CYCLE - input.chars().map(REVERSE_COLOR_ORDER::indexOf).max().orElse(0);
    }
}
