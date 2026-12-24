package nl.schmeetz.aoc.helpers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import nl.schmeetz.aoc.log.Logger;

public class Input {

    private static final String EXAMPLE_FILE_DIRECTORY = "src/main/resources/y%d/examples/Day%d";
    private static final String INPUT_FILE_DIRECTORY = "src/main/resources/y%d/inputs/Day%d";

    private static final Logger<Input> LOG = Logger.getLogger(Input.class);

    private Input() {
        // Static class
    }

    public static Stream<String> getAsStream() {
        try {
            return Files.lines(getFileAsPath());
        } catch (final IOException e) {
            throw new RuntimeException("Failed to execute Files.lines()", e);
        }
    }

    private static Path getFileAsPath() {
        final var fileName = Metadata.IS_EXAMPLE
                ? EXAMPLE_FILE_DIRECTORY.formatted(Metadata.YEAR, Metadata.DAY)
                : INPUT_FILE_DIRECTORY.formatted(Metadata.YEAR, Metadata.DAY);

        LOG.debug("Using file {0}", fileName);
        return Path.of(fileName);
    }

    public static String getAsString() {
        try {
            return Files.readString(getFileAsPath()).trim();
        } catch (final IOException e) {
            throw new RuntimeException("Failed to execute Files.readString()", e);
        }
    }

    public static String[] getAsSplitString(final String delimiter) {
        return getAsString().split(delimiter);
    }

    public static List<String> getAsList() {
        try {
            return Files.readAllLines(getFileAsPath());
        } catch (final IOException e) {
            throw new RuntimeException("Failed to execute Files.lines()", e);
        }
    }

    public static char[][] getAs2DCharArray() {
        final var inputList = getAsList();

        final var width = inputList.getFirst().length();
        final var height = inputList.size();
        final var charArray = new char[width][height];

        LOG.debug("Width: {0}", width);
        LOG.debug("Height: {0}", height);

        for (int y = 0; y < height; y++) {
            final var line = inputList.get(y);

            for (int x = 0; x < width; x++) {
                charArray[y][x] = line.charAt(x);
            }
        }

        return charArray;
    }
}
