package nl.schmeetz.aoc.y2026.day5;

public interface Instruction {

    String IS_APPEND = "\\d";
    String IS_MULTIPLY = "\\*\\d";
    String IS_DIVIDE = "/\\d";
    String IS_REPLACE = "\\d->\\d";
    String IS_OCTAL = "oct";
    String IS_BKSP = "bksp";
    
    String ZERO = "0";

    default String execute(final String value) {
        final var result = normalize(executeImpl(value));

        if (result.length() > 4) {
            return value;
        }
        return result;
    }

    private String normalize(final String value) {
        if (value.length() == 1) {
            return value;
        }

        return value.replaceFirst("^0+", "");
    }

    String executeImpl(final String value);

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
