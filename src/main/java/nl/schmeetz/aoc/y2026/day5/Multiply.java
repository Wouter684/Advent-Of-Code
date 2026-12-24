package nl.schmeetz.aoc.y2026.day5;

public class Multiply implements Instruction {

    private final int multiplyBy;

    public Multiply(final String multiplyBy) {
        this.multiplyBy = Integer.parseInt(multiplyBy.substring(1));
    }

    @Override
    public int executeImpl(final int value) {
        return value * multiplyBy;
    }
}
