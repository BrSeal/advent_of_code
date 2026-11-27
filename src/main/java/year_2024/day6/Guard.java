package year_2024.day6;

import static year_2024.day6.Direction.*;

class Guard {
    private static final int ALL_DIRECTIONS = 1 + 2 + 4 + 8;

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
                Direction d = Direction.getDirectionByMarker(map[h][w]);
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
        if (map[x + direction.dx][y + direction.dy] == OBSTACLE) {
            turnRight();
        } else {
            x += direction.dx;
            y += direction.dy;
        }
        isCycled();
    }

    private void markCurrentSpotAsVisited() {
        if (map[x][y] == 0) {
            count++;
        }
        map[x][y] = ALL_DIRECTIONS & (direction.marker + map[x][y]);
    }

    private void isCycled() {
        if(
                (direction == UP && (map[x][y] & UP.marker) == UP.marker) ||
                (direction == RIGHT && (map[x][y] & RIGHT.marker) == RIGHT.marker) ||
                (direction == DOWN && (map[x][y] & DOWN.marker) == DOWN.marker) ||
                (direction == LEFT && (map[x][y] & LEFT.marker) == LEFT.marker)
        ){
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
