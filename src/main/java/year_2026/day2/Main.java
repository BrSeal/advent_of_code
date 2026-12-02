package year_2026.day2;


import common.InputParser;
import java.util.*;

public class Main {
  private static final char[] PATH_CHUNK = "roygbv".toCharArray();

  private static final String RESOURCE_PATH = "src/main/resources/2026/2.txt";

  private final String waypoints;

  private final Map<Character, Map<Character,Integer>> dinstances;

  private Main() {
    waypoints  = InputParser.parse(RESOURCE_PATH);
    dinstances  = new HashMap<>();

    for(int i = 0; i < PATH_CHUNK.length; i++) {
      HashMap<Character,Integer> dist = new HashMap<>();

      for (int j = 0;  j < PATH_CHUNK.length; j++) {
        dist.put(PATH_CHUNK[(j+i +1)%PATH_CHUNK.length], j+1);
      }

      dinstances.put(PATH_CHUNK[i], dist);
    }
  }

  public static void main(String[] args) {
    Main solution = new Main();

    System.out.println(solution.solve());
    System.out.println(solution.solve2());
  }

  private long solve() {
    long distance = 0;

    char currentPosition = 'r';
    for(char waypoint : waypoints.toCharArray()){
      distance += dinstances.get(currentPosition).get(waypoint);
      currentPosition = waypoint;
    }
    return distance;
  }

  private long solve2() {
    return 0;
  }
}
