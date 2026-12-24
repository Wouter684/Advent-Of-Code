package nl.schmeetz.aoc.y2026.day5;

public class Bksp implements Instruction {

    @Override
    public int executeImpl(final int value) {
        return value / 10;
    }
}
