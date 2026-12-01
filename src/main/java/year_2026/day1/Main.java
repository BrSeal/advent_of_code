package year_2026.day1;

import static java.util.stream.Collectors.*;

import common.InputParser;
import java.util.*;
import java.util.function.Function;

public class Main {
  private static final String RESOURCE_PATH = "src/main/resources/2026/1.txt";

  private final List<Integer> ids = InputParser.parseToList(RESOURCE_PATH, Integer::parseInt);

  public static void main(String[] args) {
    Main solution = new Main();

    System.out.println(solution.solve());
    System.out.println(solution.solve2());
  }

  private long solve() {
    return findProductOfThree(Common.MOST_COMMON);
  }

  private long solve2() {
    return findProductOfThree(Common.LEAST_COMMON);
  }

  private long findProductOfThree(Common type) {
    int mask = 1000;

    Comparator<Long> comparator = Long::compareTo;
    if(type == Common.MOST_COMMON) comparator = comparator.reversed();

    return ids.stream()
        .collect(groupingBy(Function.identity(), counting()))
        .entrySet().stream()
        .map(entry -> entry.getValue() * mask + entry.getKey())
        .sorted(comparator)
        .limit(3)
        .map(value -> value % mask)
        .reduce((a, b) -> a * b)
        .orElse(Long.MIN_VALUE);
  }

  private enum Common {
    MOST_COMMON,
    LEAST_COMMON
  }
}
