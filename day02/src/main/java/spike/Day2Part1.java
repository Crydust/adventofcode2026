package spike;

import java.io.IOException;
import java.util.List;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Objects.requireNonNull;

public class Day2Part1 {
    static void main() throws IOException {
        System.out.println("16 = " + distance("obbvb", "roygbv"));
        System.out.println("11 = " + distance("roygbv", "roygbv"));
        System.out.println("30 = " + distance("vbgyor", "roygbv"));
        System.out.println("35 = " + distance("vvvvvv", "roygbv"));
        String program = readInputLines("/input.txt").getFirst();
        System.out.println("distance = " + distance(program, "roygbv"));
    }

    public static int distance(String program, String waypoints) {
        int currentWaypointIndex = 0;
        int waypointsLength = waypoints.length();
        for (int currentProgramIndex = 0; currentProgramIndex < program.length(); currentProgramIndex++) {
            char currentProgramChar = program.charAt(currentProgramIndex);
            currentWaypointIndex++;
            while (waypoints.charAt(currentWaypointIndex % waypointsLength) != currentProgramChar) {
                currentWaypointIndex++;
            }
        }
        return currentWaypointIndex;
    }

    @SuppressWarnings("SameParameterValue")
    private static List<String> readInputLines(String name) throws IOException {
        try (var in = requireNonNull(Day2Part1.class.getResourceAsStream(name))) {
            return new String(in.readAllBytes(), UTF_8).lines().toList();
        }
    }
}
