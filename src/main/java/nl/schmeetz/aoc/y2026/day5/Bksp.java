package nl.schmeetz.aoc.y2026.day5;

public class Bksp implements Instruction {

    @Override
    public String executeImpl(final String value) {
        if (value.length() == 1) {
            return ZERO;
        }

        return value.substring(0, value.length() - 1);
    }
}
