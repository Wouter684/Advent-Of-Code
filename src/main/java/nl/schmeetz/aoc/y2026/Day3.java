package nl.schmeetz.aoc.y2026;

import java.util.Arrays;
import java.util.stream.IntStream;

import nl.schmeetz.aoc.helpers.Day;
import nl.schmeetz.aoc.helpers.Input;
import nl.schmeetz.aoc.log.Logger;

@SuppressWarnings("unused") // The class is instantiated and called from the Starter.java class
public class Day3 extends Day {

    private static final Logger<Day3> LOG = Logger.getLogger(Day3.class);

    private static final char TREE = '#';
    private static final char EMPTY = '.';

    private final char[][] grid;
    private final int height;
    private final int width;

    public Day3() {
        this.grid = Input.getAs2DCharArray();
        this.height = this.grid.length;
        this.width = this.grid[0].length;
    }

    @Override
    protected Long partOne() {
        final var treeIndexes = Arrays.stream(grid)
                .map(this::getTreeIndexes)
                .toArray(int[][]::new);

        return IntStream.range(0, treeIndexes.length - 1)
                .filter(i -> treeIndexes[i].length > 1)
                .mapToLong(i -> checkRow(i, treeIndexes[i]))
                .sum();
    }

    private int[] getTreeIndexes(final char[] line) {
        return IntStream.range(0, line.length)
                .filter(i -> line[i] == TREE)
                .toArray();
    }

    private long checkRow(final int row, final int[] columns) {
        final var maxDistance = height - row - 1;

        return IntStream.range(0, columns.length - 1)
                .mapToLong(i -> {
                    final var columnOne = columns[i];
                    return Arrays.stream(columns, i + 1, columns.length)
                            .takeWhile(columnTwo -> columnTwo <= columnOne + maxDistance)
                            .filter(columnTwo -> isSquare(row, columnOne, columnTwo))
                            .count();
                })
                .sum();
    }

    private boolean isSquare(final int row, final int columnOne, final int columnTwo) {
        final var newIndex = row + (columnTwo - columnOne);
        return hasTree(newIndex, columnOne) && hasTree(newIndex, columnTwo);
    }

    private boolean hasTree(final int row, final int col) {
        return grid[row][col] == TREE;
    }

    @Override
    protected Object partTwo() {
        return null;
    }
}
