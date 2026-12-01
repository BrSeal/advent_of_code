package year_2024.day16;

import static java.lang.Math.min;

import common.*;

import java.util.*;

class Main {

  private static final String RESOURCE_PATH = "src/main/resources/2024/16.txt";

  static final char WALL = '#';
  static final char START = 'S';
  static final char FINISH = 'E';

  private static final int TURN_COST = 1000;
  private static final int STEP_COST = 1;

  // each cell has 4 layers for any direction
  private final CellInfo[][][] map;

  private int startX;
  private int startY;
  private int finishX;
  private int finishY;

  private Main() {
    var input = InputParser.parseToList(RESOURCE_PATH, String::toCharArray);

    map = new CellInfo[input.size()][input.getFirst().length][Direction.values().length];

    for (int x = 0; x < map.length; x++) {
      for (int y = 0; y < map[0].length; y++) {
        for (Direction d : Direction.values()) {
          CellInfo cellInfo = new CellInfo(input.get(x)[y] == WALL);

          if (input.get(x)[y] == START) {
            startX = x;
            startY = y;
          } else if (input.get(x)[y] == FINISH) {
            finishX = x;
            finishY = y;
          }

          map[x][y][d.ordinal()] = cellInfo;
        }
      }
    }
  }

  public static void main(String[] args) {
    Main solution = new Main();
    solution.calcDistances();

    System.out.println(solution.solve());
    System.out.println(solution.solve2());
  }

  private void calcDistances() {
    ArrayDeque<DequeContext> queue = new ArrayDeque<>();

    queue.add(new DequeContext(startX, startY, Direction.RIGHT, 0));

    while (!queue.isEmpty()) {
      var context = queue.poll();
      int x = context.x();
      int y = context.y();
      Direction direction = context.direction();

      int pathCost = context.pathCost();

      CellInfo cell = getCell(x, y, direction);

      if (cell.isWall) {
        continue;
      }

      if (cell.pathCost < pathCost) {
        continue;
      }

      cell.pathCost = pathCost;

      queue.add(new DequeContext(x + direction.dX, y + direction.dY, direction, pathCost + STEP_COST));
      for (var otherDirection : Direction.values()) {
        if (otherDirection == direction) continue;
        queue.add(new DequeContext(x, y, otherDirection, pathCost + TURN_COST));
      }
    }
  }

  private int solve() {
    return minPathCost(finishX, finishY);
  }

  private int solve2() {
    return getAllPathCells().size();
  }

  private HashSet<Pair<Integer, Integer>> getAllPathCells() {
    HashSet<Pair<Integer, Integer>> pathCells = new HashSet<>();

    Queue<DequeContext> queue = new ArrayDeque<>();

    int finishCellMinCost = minPathCost(finishX, finishY);
    for (Direction d : Direction.values()) {
      queue.add(new DequeContext(finishX, finishY, d, finishCellMinCost));
    }

    while (!queue.isEmpty()) {
      DequeContext context = queue.poll();
      int x = context.x();
      int y = context.y();
      Direction d = context.direction();
      int pathCost = context.pathCost();

      pathCells.add(new Pair<>(x, y));
      //check all verticals (turns)
      for (Direction direction : Direction.values()) {
        int verticalNeighbourPathCost = getCell(x, y, direction).pathCost;
        if (verticalNeighbourPathCost == pathCost - TURN_COST) {
          queue.add(new DequeContext(x, y, direction, verticalNeighbourPathCost));
        }
      }

      //check horizontal (step) no need for cycle because horizontally we can move only in one direction
      int horizontalNeighbourPathCost = getCell(x - d.dX, y- d.dY, d).pathCost;
      if(horizontalNeighbourPathCost == pathCost - STEP_COST) {
        queue.add(new DequeContext(x - d.dX, y- d.dY, d, horizontalNeighbourPathCost));
      }
    }

    return pathCells;
  }


  private int minPathCost(int x, int y) {
    int min = Integer.MAX_VALUE;

    for (var cell : map[x][y]) {
      min = min(min, cell.pathCost);
    }

    return min;
  }

  private CellInfo getCell(int x, int y, Direction direction) {
    return map[x][y][direction.ordinal()];
  }
}
