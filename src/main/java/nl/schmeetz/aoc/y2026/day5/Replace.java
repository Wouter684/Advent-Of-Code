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
    public int executeImpl(final int value) {
        final var str = String.valueOf(value);
        final var replaced = str.replace(from, to);

        return Integer.parseInt(replaced);
    }
}
