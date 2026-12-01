package year_2024.day10;

import common.Pair;

class StartOfTrail {
    Pair<Integer, Integer> coordinates;
    int rating;

    protected StartOfTrail(int x, int y, int rating) {
        this.coordinates = new Pair<>(x, y);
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
