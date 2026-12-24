package nl.schmeetz.aoc.y2026.day5;

public class Divide implements Instruction {

    private final int divideBy;

    public Divide(final String divideBy) {
        this.divideBy = Integer.parseInt(divideBy.substring(1));
    }

    @Override
    public int executeImpl(final int value) {
        return value / divideBy;
    }
}
