package nl.schmeetz.aoc.helpers;

public final class ConsolePrinter {

    private ConsolePrinter() {
        // Static class
    }

    public static void printDayStart(final int part) {
        System.out.println("=====================================");
        System.out.printf(
                "Running part %s of day %d%n",
                part == 0 ? "1 and 2" : part,
                Metadata.DAY);
        System.out.println("=====================================");
    }

    public static void printPartOne(final Object result) {
        print("one", getStringOrNoResult(result));
    }

    private static String getStringOrNoResult(final Object result) {
        return result == null ? "No result!" : result.toString();
    }

    private static void print(final String part, final String result) {
        System.out.printf("Part %s result: %s%n", part, result);
        System.out.println("=====================================");
    }

    public static void printPartTwo(final Object result) {
        print("two", getStringOrNoResult(result));
    }

}
