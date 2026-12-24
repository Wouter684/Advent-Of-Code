package nl.schmeetz.aoc.helpers;

public enum Part {
    FULL("1 and 2"),
    ONE("1"),
    TWO("2");

    public static Part parse(final int part) {
        return switch (part) {
            case 0 -> FULL;
            case 1 -> ONE;
            case 2 -> TWO;
            default -> throw new IllegalArgumentException("Cannot parse part " + part);
        };
    }

    public static Part parse(final String part) {
        return parse(Integer.parseInt(part));
    }

    Part(final String partString) {
        this.partString = partString;
    }

    private final String partString;

    @Override
    public String toString() {
        return this.partString;
    }
}
