package year_2026.day3;

import common.InputParser;
import java.util.*;

public class Main {

  private static final String RESOURCE_PATH = "src/main/resources/2026/3.txt";

  public static final char TREE = '#';

  private final char[][] input;

  private Main() {
    input = InputParser.parseToList(RESOURCE_PATH, String::toCharArray).toArray(char[][]::new);
  }

  public static void main(String[] args) {
    Main solution = new Main();
    long start = System.currentTimeMillis();
    System.out.println(solution.solve());
    System.out.println("time: " + (System.currentTimeMillis() - start) + " ms");
    System.out.println(solution.solve2());
  }

  private long solve() {
    return countSquares(input);
  }

  private long solve2() {
    return 0;
  }

  private int countSquares(char[][] treesMap) {
    int squaresCount = 0;

    List<List<Integer>> treeIndexes = Arrays.stream(treesMap)
        .map(arr -> {
          List<Integer> treeIndexesInLine = new HashList<>();
          for (int i = 0; i < arr.length; i++) {
            if (arr[i] == TREE) treeIndexesInLine.add(i);
          }

          return treeIndexesInLine;
        })
        .toList();

    for (int upIndex = 0; upIndex < treeIndexes.size() - 1; upIndex++) {
      for (int j = 0; j < treeIndexes.get(upIndex).size() - 1; j++) {
        var left = treeIndexes.get(upIndex).get(j);

        for (int rightIndex = j + 1; rightIndex < treeIndexes.get(upIndex).size(); rightIndex++) {
          var right = treeIndexes.get(upIndex).get(rightIndex);

          int botomIndex = upIndex + right - left;
          if (botomIndex >= treeIndexes.size()) {
            break;
          }

          var bottomSide = treeIndexes.get(botomIndex);

          if (bottomSide.contains(left) && bottomSide.contains(right)) {
            squaresCount++;
          }
        }
      }
    }
    return squaresCount;
  }
}
