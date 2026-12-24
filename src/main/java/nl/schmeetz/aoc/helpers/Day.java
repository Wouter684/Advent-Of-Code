package nl.schmeetz.aoc.helpers;

public interface Day {

    default void fullDay() {
        ConsolePrinter.printPartOne(partOne());
        ConsolePrinter.printPartTwo(partTwo());
    }

    Object partOne();

    Object partTwo();

}
