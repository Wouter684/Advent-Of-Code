package nl.schmeetz.aoc.y2026;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import nl.schmeetz.aoc.helpers.Day;
import nl.schmeetz.aoc.helpers.Input;

@SuppressWarnings("unused") // The class is instantiated and called from the Starter.java class
public class Day6 extends Day {

    private final Map<Integer, Set<Integer>> connectionMap;

    private final int distanceToCenter;

    public Day6() {
        this.connectionMap = createConnectionMap();
        this.distanceToCenter = (int) Math.sqrt(this.connectionMap.size()) - 1;
    }

    private Map<Integer, Set<Integer>> createConnectionMap() {
        final var map = new HashMap<Integer, Set<Integer>>();

        for (final var connection : Input.getAsList()) {
            final var split = connection.split("-");
            final var id = Integer.parseInt(split[0]);
            final var connectedIds = Arrays.stream(split[1].split(",")).map(Integer::parseInt).collect(Collectors.toSet());

            addToMap(id, connectedIds, map);
            connectedIds.forEach(connectedId -> addToMap(connectedId, Set.of(id), map));
        }

        return map;
    }

    private void addToMap(final int id, final Set<Integer> connectedIds, final Map<Integer, Set<Integer>> map) {
        map.computeIfAbsent(id, _ -> new HashSet<>()).addAll(connectedIds);
    }

    @Override
    protected Object partOne() {
        final var corner = findCorners().findFirst().orElseThrow();

        final var lightsWalkedFromStart = getLightsAtDistanceToCenter(corner);

        final var otherCorner = findCorners()
                .filter(lightsWalkedFromStart::contains)
                .findFirst()
                .orElseThrow();

        final var lightsWalkedFromOther = getLightsAtDistanceToCenter(otherCorner);
        lightsWalkedFromOther.retainAll(lightsWalkedFromStart);

        return lightsWalkedFromOther.iterator().next();
    }

    private Stream<Integer> findCorners() {
        return this.connectionMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue().size() == 2)
                .map(Entry::getKey);
    }

    private Set<Integer> getLightsAtDistanceToCenter(final int startPoint) {
        final var passedLights = new BitSet(connectionMap.size());
        passedLights.set(startPoint);
        final var lightQueue = new ArrayDeque<>(Set.of(startPoint));

        for (int distance = 0; distance < distanceToCenter; distance++) {
            for (int remaining = lightQueue.size(); remaining > 0; remaining--) {
                final var nextLight = lightQueue.poll();
                passLightsAndAddNewToQueue(nextLight, lightQueue, passedLights);
            }
        }

        return new HashSet<>(lightQueue);
    }

    private void passLightsAndAddNewToQueue(
            final Integer startLight,
            final Queue<Integer> walkQueue,
            final BitSet passedLights) {
        for (final var light : connectionMap.get(startLight)) {
            if (!passedLights.get(light)) {
                passedLights.set(light);
                walkQueue.add(light);
            }
        }
    }

    @Override
    protected Object partTwo() {
        return null;
    }
}
