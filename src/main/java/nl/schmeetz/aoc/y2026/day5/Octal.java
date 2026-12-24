package nl.schmeetz.aoc.y2026.day5;

public class Octal implements Instruction {

    @Override
    public String executeImpl(final String value) {
        if (ZERO.equals(value)) {
            return value;
        }

        return Long.toOctalString(Long.parseLong(value));
    }
}
