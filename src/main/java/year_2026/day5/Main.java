package year_2026.day5;

import common.InputParser;
import java.util.*;
import java.util.function.Function;
import java.util.regex.*;

public class Main {
  private static final String RESOURCE_PATH = "src/main/resources/2026/5.txt";

  private static final String ARGUMENT_1 = "arg1";
  private static final String ARGUMENT_2 = "arg2";

  private static final Pattern DIGIT_PATTERN =    Pattern.compile("\\d+");
  private static final Pattern MULTIPLY_PATTERN = Pattern.compile("\\*(?<%s>\\d+)".formatted(ARGUMENT_1));
  private static final Pattern DIVIDE_PATTERN =   Pattern.compile("/(?<%s>\\d+)".formatted(ARGUMENT_1));
  private static final Pattern REPLACE_PATTERN =  Pattern.compile("(?<%s>\\d+)->(?<%s>\\d+)".formatted(ARGUMENT_1, ARGUMENT_2));
  private static final Pattern OCT_PATTERN =      Pattern.compile("oct");
  private static final Pattern BACKSPACE_PATTERN =Pattern.compile("bksp");

  private static final int INITIAL_INPUT = 0;

  private final List<Function<Integer, Integer>> buttons = new ArrayList<>();

  private Main() {
    String rawInput = InputParser.parse(RESOURCE_PATH);

    String[] rawButtons = rawInput.substring(1, rawInput.length() - 1).split("] \\[");
    for (String rawAction : rawButtons) {
      Matcher matcher = DIGIT_PATTERN.matcher(rawAction);
      if(matcher.matches()) {
        int digit = Integer.parseInt(rawAction);
        buttons.add(current -> current * 10 + digit);
      }

      matcher = MULTIPLY_PATTERN.matcher(rawAction);
      if(matcher.matches()) {
        int digit = Integer.parseInt(matcher.group(ARGUMENT_1));
        buttons.add(current -> current * digit);
      }

      matcher = DIVIDE_PATTERN.matcher(rawAction);
      if(matcher.matches()) {
        int digit = Integer.parseInt(matcher.group(ARGUMENT_1));
        buttons.add(current -> current / digit);
      }

      matcher = REPLACE_PATTERN.matcher(rawAction);
      if(matcher.matches()) {
        int first = Integer.parseInt(matcher.group(ARGUMENT_1));
        int second = Integer.parseInt(matcher.group(ARGUMENT_2));
        buttons.add(current -> replace(current, first, second));
      }

      matcher = OCT_PATTERN.matcher(rawAction);
      if(matcher.matches()) {
        buttons.add(this::toOct);
      }

      matcher = BACKSPACE_PATTERN.matcher(rawAction);
      if(matcher.matches()) {
        buttons.add(current -> current/10);
      }
    }
  }

  private int replace(int number, int digit, int target) {
    if(number == 0) {
      return target;
    }
    // 12345 3 -> 7
    int delta = target - digit;
    int pos = 1;
    while (pos <= number) {
      int currentDigit = number / pos % 10;
      if(currentDigit == digit) {
        number += delta * pos;
      }

      pos*=10;
    }
    return number;
  }

  private int toOct(int number) {
    int octal = 0;
    int placeValue = 1;

    while (number > 0) {
      int remainder = number % 8;
      octal += remainder * placeValue;
      number /= 8;
      placeValue *= 10;
    }
    return octal;
  }

  public static void main(String[] args) {
    Main solution = new Main();

    System.out.println(solution.solve());
    System.out.println(solution.solve2());
  }

  private int solve() {
    Set<Integer> variants = new HashSet<>();
    for (var a : buttons) {
      for (var b : buttons) {
        for (var c : buttons) {
          variants.add(a.andThen(b).andThen(c).apply(INITIAL_INPUT));
        }
      }
    }
    return variants.stream().mapToInt(it -> it).sum();
  }

  private long solve2() {
    Set<Integer> allPossibleIntegers = new HashSet<>();

    Queue<Integer> queue = new ArrayDeque<>();

    queue.add(INITIAL_INPUT);

    while (!queue.isEmpty()) {
      int current = queue.poll();

      allPossibleIntegers.add(current);

      for(var button : buttons) {
        int next = button.apply(current);

        if(next == current) {
          continue;
        }

        if(allPossibleIntegers.contains(next)) {
          continue;
        }

        if(next > 9999) {
          continue;
        }

        queue.add(next);
      }
    }

    return allPossibleIntegers.stream().mapToLong(it-> it).sum();
  }
}
