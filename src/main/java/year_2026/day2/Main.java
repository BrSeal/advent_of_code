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
      for (int j = 0;  j < PATH_CHUNK.length; j++) {
        Map<Character,Integer> current = dinstances.putIfAbsent(PATH_CHUNK[i], new HashMap<>());
        current.put(PATH_CHUNK[j], i+j);
      }
    }
  }

  public static void main(String[] args) {
    Main solution = new Main();

    System.out.println(solution.solve());
    System.out.println(solution.solve2());
  }

  private long solve() {
    return 0;
  }

  private long solve2() {
    return 0;
  }
}
