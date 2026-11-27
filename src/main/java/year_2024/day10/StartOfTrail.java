package year_2024.day10;

import common.Point;

class StartOfTrail {
    Point coordinates;
    int rating;

    protected StartOfTrail(int x, int y, int rating) {
        this.coordinates = new Point(x, y);
        this.rating = rating;
    }

  @Override
  public final boolean equals(Object object) {
    if (!(object instanceof StartOfTrail that)) return false;

    return coordinates.equals(that.coordinates);
  }

  @Override
  public int hashCode() {
    return coordinates.hashCode();
  }
}
