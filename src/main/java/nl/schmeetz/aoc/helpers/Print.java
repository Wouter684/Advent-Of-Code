package nl.schmeetz.aoc.helpers;

public final class Print {

    private Print() {
        // Static class
    }

    public static void startDay(final Part part) {
        System.out.println("=====================================");
        System.out.printf(
                "Running part %s of day %d%n",
                part,
                Metadata.DAY);
        System.out.println("=====================================");
    }

    public static void result(final Object result, final Part part) {
        System.out.printf("Part %s result: %s%n", part, getStringOrNoResult(result));
        System.out.println("=====================================");
    }

    private static String getStringOrNoResult(final Object result) {
        return result == null ? "No result!" : result.toString();
    }

}
