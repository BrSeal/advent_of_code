package year_2024.day16;

import common.Direction;
import java.util.*;

public class CellInfo {
  final boolean isWall;
  int pathCost = Integer.MAX_VALUE;

  public CellInfo(boolean isWall) {
    this.isWall = isWall;
  }

  @Override
  public String toString() {
    return "(pathCost:"+pathCost+") turns: " + pathCost / 1000 + ", steps: " + pathCost % 1000;
  }
}
