package year_2026.day6;

import common.InputParser;
import java.util.*;
import java.util.regex.*;

public class Main {
  private static final String RESOURCE_PATH = "src/main/resources/2026/6.txt";

  private static final Pattern LIGHT_ID_PATTERN = Pattern.compile("\\d+");

  private static final int NOT_PRESENT = -1;

  private final Map<Integer,Set<Integer>> edges;

  private final int[][] map;

  private Main() {
    edges = getEdges();

    map = restoreMap();
  }

  private Map<Integer,Set<Integer>> getEdges() {
    Map<Integer,Set<Integer>> edges = new HashMap<>();

    List<String> rawInput = InputParser.parseToList(RESOURCE_PATH);

    for (String rawString : rawInput) {
      parseInputString(rawString, edges);
    }
    return edges;
  }

  private static void parseInputString(String rawString, Map<Integer,Set<Integer>> edges) {
    Matcher matcher = LIGHT_ID_PATTERN.matcher(rawString);
    List<Integer> ids = new ArrayList<>();
    while (matcher.find()) {
      ids.add(Integer.parseInt(matcher.group()));
    }

    int baseId = ids.getFirst();

    for (int i = 1; i < ids.size(); i++) {
      int id = ids.get(i);

      edges.computeIfAbsent(baseId, k -> new HashSet<>());
      edges.get(baseId).add(id);

      edges.computeIfAbsent(id, k -> new HashSet<>());
      edges.get(id).add(baseId);
    }
  }

  private int[][] restoreMap() {
    int length = (int) Math.sqrt(edges.size());

    int[][] map = new int[length][length];
    map[0][0] = findCorner();
    for(var obj : edges.get(map[0][0])) {
      edges.get(obj).remove(map[0][0]);
    };


    for (int i = 0; i < length; i++) {
      for (int j = 0; j < length; j++) {
        if(i == 0 && j == 0) continue; // костыль для стартовой ячейки

        int upperNeighbour = i - 1 >= 0 ? map[i - 1][j] : NOT_PRESENT;
        int leftNeighbour = j - 1 >= 0 ? map[i][j - 1] : NOT_PRESENT;

        int intersection = findIntersection(upperNeighbour, leftNeighbour);
        removeUsedEdge(leftNeighbour, intersection);
        removeUsedEdge(upperNeighbour, intersection);

        map[i][j] = intersection;
      }
    }

    return map;
  }

  private Integer findCorner() {
    for(var entry : edges.entrySet()) {
      if(entry.getValue().size() == 2) {
        return entry.getKey();
      }
    }

    return NOT_PRESENT;
  }

  private int findIntersection(int upperNeighbour, int leftNeighbour) {
    if(upperNeighbour == NOT_PRESENT) {
      return getSingleNeighbourIntersection(leftNeighbour);
    }

    if(leftNeighbour == NOT_PRESENT) {
      return getSingleNeighbourIntersection(upperNeighbour);
    }

    Set<Integer> upper = edges.get(upperNeighbour);

    for(var n : edges.get(leftNeighbour)) {
      if(upper.contains(n)) return n;
    }

    return NOT_PRESENT;
  }

  private int getSingleNeighbourIntersection(int neighbour) {
    int minN = NOT_PRESENT;
    int minNeighbours = Integer.MAX_VALUE;

    for(int n : edges.get(neighbour)) {
      if(minNeighbours > edges.get(n).size()) {
        minNeighbours = edges.get(n).size();
        minN = n;
      }
    }

    return minN;
  }

  private void removeUsedEdge(int first, int second) {
    if(first != NOT_PRESENT) {
      edges.get(first).remove(second);
    }

    if(second != NOT_PRESENT) {
      edges.get(second).remove(first);
    }
  }

  public static void main(String[] args) {
    Main solution = new Main();

    System.out.println(solution.solve());
    System.out.println(solution.solve2());
  }

  private int solve() {
    return map[map.length / 2][map.length / 2];
  }

  private int solve2() {
    return 0;
  }
}
