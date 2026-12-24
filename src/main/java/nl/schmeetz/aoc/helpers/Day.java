package nl.schmeetz.aoc.helpers;

public abstract class Day {

    public final void run(final Part part) {
        switch (part) {
            case Part.FULL -> fullDay();
            case Part.ONE -> Print.result(partOne(), part);
            case Part.TWO -> Print.result(partTwo(), part);
            default -> throw new IllegalArgumentException("No more than two parts per day!");
        }
    }

    protected void fullDay() {
        Print.result(partOne(), Part.ONE);
        Print.result(partTwo(), Part.TWO);
    }

    protected abstract Object partOne();

    protected abstract Object partTwo();

}
