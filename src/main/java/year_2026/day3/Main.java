package year_2026.day3;

import common.*;
import java.util.*;

public class Main {

  private static final String RESOURCE_PATH = "src/main/resources/2026/3.txt";

  public static final char TREE = '#';

  private final char[][] treesMap;

  private final List<List<Integer>> treeIndexes;

  private Main() {
    treesMap = InputParser.parseToList(RESOURCE_PATH, String::toCharArray).toArray(char[][]::new);

    treeIndexes = Arrays.stream(treesMap)
        .map(arr -> {
          List<Integer> treeIndexesInLine = new ArrayList<>();
          for (int i = 0; i < arr.length; i++) {
            if (arr[i] == TREE) treeIndexesInLine.add(i);
          }

          return treeIndexesInLine;
        })
        .toList();
  }

  public static void main(String[] args) {
    Main solution = new Main();

    System.out.println(solution.solve());
    System.out.println(solution.solve2());
  }

  private long solve() {
    return countSquares(0);
  }

  private long solve2() {
    int totalSquares = 0;

    for (int rotation = 0; rotation <= treesMap.length/2; rotation++) {
      totalSquares += countSquares(rotation);
    }

    return totalSquares;
  }

  //rotation - параметр показывает на сколько рядов вниз ищем вторую точку квадрата
  private int countSquares(int rotation) {
    int squaresCount = 0;

    for (int x1 = 0; x1 < treeIndexes.size(); x1++) {
      for (int j = 0; j < treeIndexes.get(x1).size(); j++) {
        squaresCount += countSquaresForTree(x1, j, rotation);
      }
    }
    return squaresCount;
  }

  private int countSquaresForTree(int x1, int j, int rotation) {
    int squaresCount = 0;

    int y1 = treeIndexes.get(x1).get(j);
    int x2 = x1 + rotation;

    // если при ротации вылетаем за пределы массива, то квадратов нет
    if(x2 >= treesMap.length) {
      return 0;
    }

    var treeRow2 = treeIndexes.get(x2);

    // проверяем каждое дерево в нужном нам ряду
    for (int y2 : treeRow2) {
      // смотрим только деревья, которые правее исходного
      if (y2 <= y1) {
        continue;
      }

      int distance = y2 - y1;

      int x3 = x2 + distance;
      int y3 = y2 - rotation;

      int x4 = x3 - rotation;
      int y4 = y3 - distance;

      if (isTree(x3, y3) && isTree(x4, y4)) {
        squaresCount++;
      }
    }

    return squaresCount;
  }

  private boolean isTree(int x, int y) {
    return isInBounds(x,y) && treesMap[x][y] == TREE;
  }

  private boolean isInBounds(int x, int y) {
    return x >= 0 && x < treesMap.length && y >= 0 && y < treesMap[x].length;
  }
}
