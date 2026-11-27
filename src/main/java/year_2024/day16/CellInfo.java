package year_2024.day16;

import common.Direction;
import java.util.*;

public class CellInfo {
  final int x;
  final int y;
  final boolean isWall;

  int pathCost = Integer.MAX_VALUE;

  EnumSet<Direction> reachedFrom = EnumSet.noneOf(Direction.class);

  public CellInfo(int x, int y, boolean isWall) {
    this.x = x;
    this.y = y;
    this.isWall = isWall;
  }

  @Override
  public int hashCode() {
    return x + y;
  }

  @Override
  public final boolean equals(Object object) {
    if (!(object instanceof CellInfo cellInfo)) return false;

    return x == cellInfo.x && y == cellInfo.y;
  }

  @Override
  public String toString() {
    return "(" + x + ", " + y + ", pathCost:"+pathCost+") turns: " + pathCost / 1000 + ", steps: " + pathCost % 1000;
  }
}
