package nl.schmeetz.aoc.y2026;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.Queue;

import nl.schmeetz.aoc.helpers.Day;
import nl.schmeetz.aoc.helpers.Input;
import nl.schmeetz.aoc.y2026.day5.Instruction;

@SuppressWarnings("unused") // The class is instantiated and called from the Starter.java class
public class Day5 extends Day {

    private static final String DELIMITER = " ";
    private static final int MAX_KNOWN_VALUE = 9999;

    private final List<Instruction> providedInstructions;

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
        return calculateSumReachableValues(3);
    }

    private long calculateSumReachableValues(final int maxPresses) {
        final var knownOutcomes = new BitSet(MAX_KNOWN_VALUE);
        knownOutcomes.set(0);

        final var inputQueue = new ArrayDeque<>(List.of(0));

        int press = 1;
        while (press <= maxPresses && !inputQueue.isEmpty()) {
            for (int remaining = inputQueue.size(); remaining > 0; remaining--) {
                pressAllButtons(inputQueue.poll(), inputQueue, knownOutcomes);
            }
            press++;
        }

        return knownOutcomes.stream().sum();
    }

    private void pressAllButtons(final Integer input, final Queue<Integer> inputQueue, final BitSet knownOutcomes) {
        for (final var instruction : providedInstructions) {
            final var result = instruction.execute(input);

            if (!knownOutcomes.get(result)) {
                knownOutcomes.set(result);
                inputQueue.add(result);
            }
        }
    }

    @Override
    protected Object partTwo() {
        return calculateSumReachableValues(Integer.MAX_VALUE);
    }
}
