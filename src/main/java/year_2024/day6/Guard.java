package year_2024.day6;

import static common.Direction.*;

import common.Direction;
import java.util.Map;

class Guard {
  static final int UP_MARKER = 1;
  static final int DOWN_MARKER = 2;
  static final int LEFT_MARKER = 4;
  static final int RIGHT_MARKER = 8;

  static final Map<Direction, Integer> markerByDirection = Map.of(
      UP, UP_MARKER,
      DOWN, DOWN_MARKER,
      RIGHT, RIGHT_MARKER,
      LEFT, LEFT_MARKER
  );

  private static final int ALL_DIRECTIONS = UP_MARKER + DOWN_MARKER + LEFT_MARKER + RIGHT_MARKER;
  private static final int OBSTACLE = -1;

  private final int[][] map;
  private int x;
  private int y;
  private Direction direction;
  protected long count;

  protected Guard(int[][] map) {
    this.map = map;

    for (int h = 0; h < map.length; h++) {
      for (int w = 0; w < map[0].length; w++) {
        Direction d = switch (map[h][w]) {
          case UP_MARKER -> UP;
          case DOWN_MARKER -> DOWN;
          case LEFT_MARKER -> RIGHT;
          case RIGHT_MARKER -> LEFT;
          default -> null;
        };
        if (d != null) {
          direction = d;
          x = h;
          y = w;
          map[h][w] = 0;
          return;
        }
      }
    }
  }

  protected void move() {
    markCurrentSpotAsVisited();
    if (map[x + direction.dX][y + direction.dY] == OBSTACLE) {
      turnRight();
    } else {
      x += direction.dX;
      y += direction.dY;
    }
    isCycled();
  }

  private void markCurrentSpotAsVisited() {
    if (map[x][y] == 0) {
      count++;
    }
    map[x][y] = ALL_DIRECTIONS & (markerByDirection.getOrDefault(direction, 0) + map[x][y]);
  }

  private void isCycled() {
    if (
        (direction == UP && (map[x][y] & UP_MARKER) == UP_MARKER) ||
            (direction == RIGHT && (map[x][y] & RIGHT_MARKER) == RIGHT_MARKER) ||
            (direction == DOWN && (map[x][y] & DOWN_MARKER) == DOWN_MARKER) ||
            (direction == LEFT && (map[x][y] & LEFT_MARKER) == LEFT_MARKER)
    ) {
      throw new IllegalStateException("cycled");
    }
  }

  private void turnRight() {
    switch (direction) {
      case RIGHT -> direction = DOWN;
      case DOWN -> direction = LEFT;
      case LEFT -> direction = UP;
      case UP -> direction = RIGHT;
    }
  }
}
