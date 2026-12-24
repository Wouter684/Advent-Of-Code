package nl.schmeetz.aoc.y2026;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import nl.schmeetz.aoc.helpers.Day;
import nl.schmeetz.aoc.helpers.Input;
import nl.schmeetz.aoc.log.Logger;
import nl.schmeetz.aoc.y2026.day5.Instruction;

@SuppressWarnings("unused") // The class is instantiated and called from the Starter.java class
public class Day5 extends Day {

    private static final Logger<Day5> LOG = Logger.getLogger(Day5.class);

    private static final String DELIMITER = " ";

    private final List<Instruction> providedInstructions;
    private Set<String> newValues;
    private Set<String> knownValues;

    public Day5() {
        this.providedInstructions = Arrays.stream(Input.getAsSplitString(DELIMITER))
                .map(this::replaceBrackets)
                .map(Instruction::getFrom)
                .toList();
    }

    private String replaceBrackets(final String s) {
        return s.replace("[", "").replace("]", "");
    }

    @Override
    protected Object partOne() {
        this.newValues = new HashSet<>(Set.of("0"));
        this.knownValues = new HashSet<>(Set.of("0"));

        int press = 1;
        do {
            executeLoop();
            press++;
        } while (press <= 3);

        return knownValues.stream().mapToLong(Long::parseLong).sum();
    }

    private void executeLoop() {
        final var results = providedInstructions.stream()
                .flatMap(instr -> pressForValues(newValues, instr))
                .filter(Predicate.not(knownValues::contains))
                .collect(Collectors.toSet());

        newValues.clear();
        newValues.addAll(results);
        knownValues.addAll(results);
    }

    private Stream<String> pressForValues(final Set<String> values, final Instruction instruction) {
        return values.stream().map(instruction::execute);
    }

    @Override
    protected Object partTwo() {
        this.newValues = new HashSet<>(Set.of("0"));
        this.knownValues = new HashSet<>(Set.of("0"));

        do {
            executeLoop();
        } while (!newValues.isEmpty());

        return knownValues.stream().mapToLong(Long::parseLong).sum();
    }
}
