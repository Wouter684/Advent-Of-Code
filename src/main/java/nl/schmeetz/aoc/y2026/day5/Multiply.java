package nl.schmeetz.aoc.y2026.day5;

public class Multiply implements Instruction {

    private final long multiplyBy;

    public Multiply(final String multiplyBy) {
        this.multiplyBy = Long.parseLong(multiplyBy.substring(1));
    }

    @Override
    public String executeImpl(final String value) {
        if (ZERO.equals(value)) {
            return value;
        }

        final var parsedValue = Long.parseLong(value);

        final var multiplied = parsedValue * multiplyBy;
        return String.valueOf(multiplied);
    }
}
