package common;

public enum Direction {
    UP(-1, 0),
    DOWN(1, 0),
    LEFT(0, -1),
    RIGHT(0, 1);

    public final int dX;
    public final int dY;

  Direction(int dX, int dY) {
    this.dX = dX;
    this.dY = dY;
  }
}
