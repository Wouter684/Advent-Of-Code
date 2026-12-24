package nl.schmeetz.aoc.y2026.day5;

public class Append implements Instruction {

    private final String appendix;

    public Append(final String appendix) {
        this.appendix = appendix;
    }

    @Override
    public String executeImpl(final String value) {
        if (ZERO.equals(value)) {
            return appendix;
        }

        return value + appendix;
    }
}
