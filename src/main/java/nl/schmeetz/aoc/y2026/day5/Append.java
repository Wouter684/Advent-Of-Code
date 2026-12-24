package nl.schmeetz.aoc.y2026.day5;

public class Append implements Instruction {

    private final int appendix;

    public Append(final String appendix) {
        this.appendix = Integer.parseInt(appendix);
    }

    @Override
    public int executeImpl(final int value) {
        return (value * 10) + appendix;
    }
}
