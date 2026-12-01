package year_2024.day16;

public class CellInfo {
  final boolean isWall;
  int pathCost = Integer.MAX_VALUE;

  public CellInfo(boolean isWall) {
    this.isWall = isWall;
  }
}
