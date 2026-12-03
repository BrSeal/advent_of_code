package year_2026.day3;

import java.util.*;

public class HashList<T> extends ArrayList<T> {
  private final Set<T> elements;

  public HashList() {
    this.elements = new HashSet<>();
  }

  @Override
  public boolean add(T t) {
    elements.add(t);
    return super.add(t);
  }

  @Override
  public boolean contains(Object o) {
    return elements.contains(o);
  }
}
