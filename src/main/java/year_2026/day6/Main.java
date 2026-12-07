package year_2026.day6;

import common.*;
import java.util.*;
import java.util.regex.*;

public class Main {
  private static final String RESOURCE_PATH = "src/main/resources/2026/6.txt";

  private static final Pattern LIGHT_ID_PATTERN = Pattern.compile("\\d+");

  private static final int NOT_PRESENT = -1;

  private static final int DESIRED_ID = 2026;

  private static final Pair<Integer, Integer> ID_1_COORDINATES = new Pair<>(47, 30);
  private static final Pair<Integer, Integer> ID_2_COORDINATES = new Pair<>(29, 59);
  private static final Pair<Integer, Integer> ID_3_COORDINATES = new Pair<>(56, 35);

  private final Map<Integer, Set<Integer>> edges;

  private final int[][] map;

  private Main() {
    edges = getEdges();
    map = restoreMap();
  }

  private Map<Integer, Set<Integer>> getEdges() {
    Map<Integer, Set<Integer>> edges = new HashMap<>();

    List<String> rawInput = InputParser.parseToList(RESOURCE_PATH);

    for (String rawString : rawInput) {
      parseInputString(rawString, edges);
    }
    return edges;
  }

  private static void parseInputString(String rawString, Map<Integer, Set<Integer>> edges) {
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
    for (var obj : edges.get(map[0][0])) {
      edges.get(obj).remove(map[0][0]);
    };

    for (int i = 0; i < length; i++) {
      for (int j = 0; j < length; j++) {
        if (i == 0 && j == 0) continue; // костыль для стартовой ячейки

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
    for (var entry : edges.entrySet()) {
      if (entry.getValue().size() == 2) {
        return entry.getKey();
      }
    }

    return NOT_PRESENT;
  }

  private int findIntersection(int upperNeighbour, int leftNeighbour) {
    if (upperNeighbour == NOT_PRESENT) {
      return getSingleNeighbourIntersection(leftNeighbour);
    }

    if (leftNeighbour == NOT_PRESENT) {
      return getSingleNeighbourIntersection(upperNeighbour);
    }

    Set<Integer> upper = edges.get(upperNeighbour);

    for (var n : edges.get(leftNeighbour)) {
      if (upper.contains(n)) return n;
    }

    return NOT_PRESENT;
  }

  private int getSingleNeighbourIntersection(int neighbour) {
    int minN = NOT_PRESENT;
    int minNeighbours = Integer.MAX_VALUE;

    for (int n : edges.get(neighbour)) {
      if (minNeighbours > edges.get(n).size()) {
        minNeighbours = edges.get(n).size();
        minN = n;
      }
    }

    return minN;
  }

  private void removeUsedEdge(int first, int second) {
    if (first != NOT_PRESENT) {
      edges.get(first).remove(second);
    }

    if (second != NOT_PRESENT) {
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

  private String solve2() {
    int rotations = 0;
    boolean isOrientedCorrect = isOrientationCorrect();
    while (!isOrientedCorrect && rotations++ < 4) {
      rotate();
      isOrientedCorrect = isOrientationCorrect();
    }

    if (!isOrientedCorrect) {
      flip();
      isOrientedCorrect = isOrientationCorrect();
    }

    rotations = 0;
    while (!isOrientedCorrect && rotations++ < 4) {
      rotate();
      isOrientedCorrect = isOrientationCorrect();
    }

    var coordinates = findCoordinates(DESIRED_ID);

    var deltas = calculateDeltas();

    return (coordinates.first() + deltas.first()) + "," + (coordinates.second() + deltas.second());
  }

  private void rotate() {
    for (int i = 0; i < map.length; i++) {
      for (int j = i + 1; j < map.length; j++) {

        map[i][j] = map[i][j] + map[j][i];
        map[j][i] = map[i][j] - map[j][i];
        map[i][j] = map[i][j] - map[j][i];
      }
    }

    flip();
  }

  private void flip() {
    for (int i = 0; i < map.length; i++) {
      for (int j = 0; j < map.length / 2; j++) {

        map[i][j] = map[i][j] + map[i][map.length - j - 1];
        map[i][map.length - j - 1] = map[i][j] - map[i][map.length - j - 1];
        map[i][j] = map[i][j] - map[i][map.length - j - 1];
      }
    }
  }

  private Pair<Integer, Integer> findCoordinates(int id) {
    for (int i = 0; i < map.length; i++) {
      for (int j = 0; j < map.length; j++) {
        if (map[i][j] == id) {
          return new Pair<>(i, j);
        }
      }
    }
    return null;
  }

  private boolean isOrientationCorrect() {
    Pair<Integer, Integer> deltas = calculateDeltas();

    boolean id1Matches =
        get(ID_1_COORDINATES.first() - deltas.first(), ID_1_COORDINATES.second() - deltas.second())
            == 1;
    boolean id2Matches =
        get(ID_2_COORDINATES.first() - deltas.first(), ID_2_COORDINATES.second() - deltas.second())
            == 2;
    boolean id3Matches =
        get(ID_3_COORDINATES.first() - deltas.first(), ID_3_COORDINATES.second() - deltas.second())
            == 3;

    return id1Matches && id2Matches && id3Matches;
  }

  private int get(int x, int y) {
    if (x < 0 || x >= map.length) {
      return NOT_PRESENT;
    }

    if (y < 0 || y >= map.length) {
      return NOT_PRESENT;
    }

    return map[x][y];
  }

  private Pair<Integer, Integer> calculateDeltas() {
    Pair<Integer, Integer> id1Coords = findCoordinates(1);
    int deltaX = ID_1_COORDINATES.first() - id1Coords.first();
    int deltaY = ID_1_COORDINATES.second() - id1Coords.second();

    return new Pair<>(deltaX, deltaY);
  }
}
