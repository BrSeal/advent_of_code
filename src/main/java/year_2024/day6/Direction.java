package year_2024.day6;

enum Direction {
    UP(-1, 0, 1),
    DOWN(1, 0, 2),
    LEFT(0, -1, 4),
    RIGHT(0, 1, 8);

    final int dx;
    final int dy;
    final int marker;

  Direction(int dx, int dy, int marker) {
    this.dx = dx;
    this.dy = dy;
    this.marker = marker;
  }

  static Direction getDirectionByMarker(int marker) {
       for (Direction direction : Direction.values()) {
           if (direction.marker == marker) {
               return direction;
           }
       }
       return null;
    }
}
