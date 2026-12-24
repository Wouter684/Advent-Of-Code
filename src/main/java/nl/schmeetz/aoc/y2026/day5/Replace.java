package nl.schmeetz.aoc.y2026.day5;

public class Replace implements Instruction {

    private static final String REPLACE_DELIMITER = "->";

    private final String from;
    private final String to;

    public Replace(final String instruction) {
        final var split = instruction.split(REPLACE_DELIMITER);

        this.from = split[0];
        this.to = split[1];
    }

    @Override
    public String executeImpl(final String value) {
        if (ZERO.equals(value) && !ZERO.equals(from)) {
            return value;
        }

        return value.replace(from, to);
    }
}
