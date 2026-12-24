package nl.schmeetz.aoc.y2026;

import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import nl.schmeetz.aoc.helpers.Day;
import nl.schmeetz.aoc.helpers.Input;

@SuppressWarnings("unused") // The class is instantiated and called from the Starter.java class
public class Day4 extends Day {
    
    private static final char UNKNOWN = '?';
    private static final char EMPTY = '\u0000';

    @Override
    protected Long partOne() {
        return Input.getAsStream()
                .map(String::trim)
                .filter(Predicate.not(String::isBlank))
                .mapToLong(this::shortestInstruction)
                .sum();
    }

    private long shortestInstruction(final String program) {
        final var knownColorPositions = knownColorPositions(program);
        final var lowerBound = distinctKnownColors(program);

        return IntStream.rangeClosed(lowerBound, program.length())
                .filter(k -> canBePrintedWith(program, knownColorPositions, k))
                .findFirst()
                .orElseThrow(
                        () -> new IllegalArgumentException(
                                "No instruction length found for program %s".formatted(program)));
    }

    private static int distinctKnownColors(final String program) {
        final var distinct = program.chars()
                .filter(c -> c != UNKNOWN)
                .distinct()
                .count();

        return (int) Math.max(distinct, 1);
    }

    private static int[] knownColorPositions(final String program) {
        return IntStream.range(0, program.length())
                .filter(i -> program.charAt(i) != UNKNOWN)
                .toArray();
    }

    private boolean canBePrintedWith(final String program, final int[] knownColorPositions, final int k) {
        final var instructionSlots = new char[k];

        for (final int position : knownColorPositions) {
            final var c = program.charAt(position);

            final var slot = position % k;

            if (instructionSlots[slot] == EMPTY) {
                instructionSlots[slot] = c;
            } else if (instructionSlots[slot] != c) {
                return false;
            }
        }

        return true;
    }

    @Override
    protected Object partTwo() {
        final var input = Input.getAsStream().collect(Collectors.joining());
        return shortestInstruction(input);
    }
}
