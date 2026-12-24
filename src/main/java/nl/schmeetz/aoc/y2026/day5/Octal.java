package nl.schmeetz.aoc.y2026.day5;

public class Octal implements Instruction {

    @Override
    public int executeImpl(final int value) {
        final var octal = Integer.toOctalString(value);

        return Integer.parseInt(octal);
    }
}
