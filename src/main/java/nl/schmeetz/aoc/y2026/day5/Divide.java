package nl.schmeetz.aoc.y2026.day5;

public class Divide implements Instruction {

    private final long divideBy;

    public Divide(final String divideBy) {
        this.divideBy = Long.parseLong(divideBy.substring(1));
    }

    @Override
    public String executeImpl(final String value) {
        if (ZERO.equals(value)) {
            return value;
        }

        final var parsedValue = Double.parseDouble(value);

        final var divided = (long) Math.floor(parsedValue / divideBy);
        return String.valueOf(divided);
    }
}
