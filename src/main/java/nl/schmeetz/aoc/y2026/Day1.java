package nl.schmeetz.aoc.y2026;

import java.util.Comparator;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import nl.schmeetz.aoc.helpers.Day;
import nl.schmeetz.aoc.helpers.Input;

@SuppressWarnings("unused") // The class is instantiated and called from the Starter.java class
public class Day1 implements Day {

    @Override
    public Object partOne() {
        return countItems()
                .sorted(Comparator.comparingLong(Entry<Long, Long>::getValue).reversed())
                .limit(3)
                .map(Entry::getKey)
                .reduce(1L, (x, y) -> x * y);
    }

    private Stream<Entry<Long, Long>> countItems() {
        return Input.getAsStream()
                .collect(Collectors.groupingBy(Long::valueOf, Collectors.counting()))
                .entrySet()
                .stream();
    }

    @Override
    public Object partTwo() {
        return countItems()
                .sorted(Comparator.comparingLong(Entry<Long, Long>::getValue))
                .limit(3)
                .map(Entry::getKey)
                .reduce(1L, (x, y) -> x * y);
    }
}
