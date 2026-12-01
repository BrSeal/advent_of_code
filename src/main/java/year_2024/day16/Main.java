package year_2024.day16;

import common.*;

import java.util.*;

public class Main {

  private static final String RESOURCE_PATH = "src/main/resources/2024/16.txt";

  static final char WALL = '#';
  static final char START = 'S';
  static final char FINISH = 'E';

  private static final Direction STARTING_DIRECTION = Direction.RIGHT;
  private static final int TURN_COST = 1000;
  private static final int STEP_COST = 1;

  private final CellInfo[][] map;

  private CellInfo start;
  private CellInfo finish;

  private Main() {
    var input = InputParser.parseToList(RESOURCE_PATH, String::toCharArray);

    map = new CellInfo[input.size()][input.getFirst().length];

    for (int i = 0; i < map.length; i++) {
      for (int j = 0; j < map[0].length; j++) {
        CellInfo cellInfo = new CellInfo(i, j, input.get(i)[j] == WALL);

        if (input.get(i)[j] == START) {
          start = cellInfo;
        } else if (input.get(i)[j] == FINISH) {
          finish = cellInfo;
        }

        map[i][j] = cellInfo;
      }
    }
  }

  public static void main(String[] args) {
    Main solution = new Main();
    solution.calcDistances();
    solution.start.reachedFrom.clear();
    System.out.println(solution.solve());
    System.out.println(solution.solve2());
  }

  private int solve() {
    return map[finish.x][finish.y].pathCost;
  }

  private void calcDistances() {
    var queue = new ArrayDeque<Triple<CellInfo, Direction, Integer>>();

    queue.add(new Triple<>(start, Direction.RIGHT, 0));

    while (!queue.isEmpty()) {
      var data = queue.poll();
      CellInfo cell = data.first();
      Direction direction = data.second();
      int pathCost = data.third();

      if(cell.isWall) {
        continue;
      }

      if(cell.pathCost < pathCost) {
        continue;
      }

      cell.pathCost = pathCost;
      cell.reachedFrom.add(direction.opposite());

      // из финиша никуда идти не надо
      if(cell == finish) {
        continue;
      }

      for(var nextDirection : Direction.values()) {
        // назад идти не надо
        if(nextDirection == direction.opposite()) {
          continue;
        }

        var nextCell = adjacentCellTo(cell, nextDirection);

        if(nextCell.isWall) {
          continue;
        }

        if(nextDirection == direction) {
          queue.add(new Triple<>(nextCell, nextDirection, cell.pathCost + STEP_COST));
        } else {
          queue.add(new Triple<>(nextCell, nextDirection, cell.pathCost + TURN_COST + STEP_COST));
        }
      }
    }
  }

  // реализовать поиск пути на графе где у каждой ячейки есть 4 ячейки, смотрящие в разные стороны и переход между которыми стоит 1000
  private int solve2() {
    for(var d : finish.reachedFrom) {
      if (adjacentCellTo(finish, d).pathCost > finish.pathCost - STEP_COST) {
        finish.reachedFrom.remove(d);
      }
    }
    return countPathTiles();
  }

  private int countPathTiles() {
    HashSet<CellInfo> pathCells = new HashSet<>();

    var queue = new ArrayDeque<CellInfo>();
    queue.add(finish);

    while (!queue.isEmpty()) {
      var cell = queue.pop();

      if(pathCells.add(cell)){
        for(var direction : cell.reachedFrom) {
          queue.add(adjacentCellTo(cell, direction));
        }
      }
    }
    printPaths(pathCells);
    return pathCells.size();
  }

  private CellInfo adjacentCellTo(CellInfo from, Direction direction) {
    return map[from.x + direction.dX][from.y + direction.dY];
  }

  private void printPaths(HashSet<CellInfo> pathCells){
    for(var r : map){
      for (var c : r){
        System.out.print( pathCells.contains(c) ? "O" : c.isWall ? "#" : ".");
      }
      System.out.println();
    }
  }

}
