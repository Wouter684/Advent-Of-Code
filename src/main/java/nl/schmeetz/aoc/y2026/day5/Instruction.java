package nl.schmeetz.aoc.y2026.day5;

public interface Instruction {

    String IS_APPEND = "\\d+";
    String IS_MULTIPLY = "\\*\\d+";
    String IS_DIVIDE = "/\\d+";
    String IS_REPLACE = "\\d+->\\d+";
    String IS_OCTAL = "oct";
    String IS_BKSP = "bksp";

    default int execute(final int value) {
        final var result = executeImpl(value);

        if (result >= 10_000) {
            return value;
        }
        return result;
    }

    int executeImpl(final int value);

    static Instruction getFrom(final String instruction) {
        if (instruction.matches(IS_APPEND))
            return new Append(instruction);
        if (instruction.matches(IS_MULTIPLY))
            return new Multiply(instruction);
        if (instruction.matches(IS_DIVIDE))
            return new Divide(instruction);
        if (instruction.matches(IS_REPLACE))
            return new Replace(instruction);
        if (instruction.matches(IS_OCTAL))
            return new Octal();
        if (instruction.matches(IS_BKSP))
            return new Bksp();

        throw new IllegalArgumentException("Unknown instruction: " + instruction);
    }
}
