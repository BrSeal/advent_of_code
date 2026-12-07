package year_2026.day6;

import common.InputParser;
import java.util.*;
import java.util.regex.*;

public class Main {
  private static final String RESOURCE_PATH = "src/main/resources/2026/6.txt";

  private static final Pattern LIGHT_ID_PATTERN = Pattern.compile("\\d+");

  private static final int NOT_PRESENT = -1;

  private final List<Set<Integer>> edges;

  private final List<Integer> corners;

  private Main() {
    edges = getEdges();

    corners = getCorners();
  }

  private List<Set<Integer>> getEdges() {
    List<Set<Integer>> edges = new ArrayList<>();

    List<String> rawInput = InputParser.parseToList(RESOURCE_PATH);

    for (String rawString : rawInput) {
      parseInputString(rawString, edges);
    }
    return edges;
  }

  private static void parseInputString(String rawString, List<Set<Integer>> edges) {
    Matcher matcher = LIGHT_ID_PATTERN.matcher(rawString);
    List<Integer> ids = new ArrayList<>();
    while (matcher.find()) {
      ids.add(Integer.parseInt(matcher.group()));
    }

    int baseId = ids.getFirst();

    for (int i = 1; i < ids.size(); i++) {
      int id = ids.get(i);

      if (edges.get(baseId) == null) edges.set(baseId, new HashSet<>());
      edges.get(baseId).add(id);

      if (edges.get(id) == null) edges.set(id, new HashSet<>());
      edges.get(id).add(baseId);
    }
  }

  private List<Integer> getCorners() {
    List<Integer> corners = new ArrayList<>();

    for (int j = 0; j < edges.size(); j++) {
      if (edges.get(j).size() == 2) {
        corners.add(j);
      }
    }

    return corners;
  }

  public static void main(String[] args) {
    Main solution = new Main();

    System.out.println(solution.solve());
    System.out.println(solution.solve2());
  }

  private int solve() {
    int length = (int) Math.sqrt(edges.size());

    int[][] map = new int[length][length];
    map[0][0] = corners.getFirst();

    for (int i = 0; i < length; i++) {
      for (int j = 0; j < length; j++) {
        if(i == 0 && j == 0) continue; // костыль для стартовой ячейки

        int upperNeighbour = i - 1 >= 0 ? map[i - 1][j] : NOT_PRESENT;
        int leftNeighbour = j - 1 >= 0 ? map[i - 1][j] : NOT_PRESENT;

        int intersection = findIntersection(upperNeighbour, leftNeighbour);
        removeUsedEdge(leftNeighbour, intersection);
        removeUsedEdge(upperNeighbour, intersection);

        map[i][j] = intersection;
      }
    }

    return map[length / 2][length / 2];
  }

  private void removeUsedEdge(int first, int second) {
    if(first != NOT_PRESENT) {
      edges.get(second).remove(first);
      edges.get(first).remove(second);
    }
  }

  private int findIntersection(int upperNeighbour, int leftNeighbour) {
    if(upperNeighbour == NOT_PRESENT) {
      return edges.get(leftNeighbour).iterator().next();
    }

    if(leftNeighbour == NOT_PRESENT) {
      return edges.get(upperNeighbour).iterator().next();
    }

    Set<Integer> upper = edges.get(upperNeighbour);

    for(var n : edges.get(leftNeighbour)) {
      if(upper.contains(n)) return n;
    }

    return NOT_PRESENT;
  }

  private int solve2() {
    return 0;
  }
}
