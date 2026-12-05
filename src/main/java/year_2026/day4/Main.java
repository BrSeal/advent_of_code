package year_2026.day4;

import common.InputParser;
import java.util.*;

public class Main {
  private static final String RESOURCE_PATH = "src/main/resources/2026/4.txt";
  private static final char WILDCARD = '?';

  private final List<String> barcodes;

  private Main() {
    barcodes = InputParser.parseToList(RESOURCE_PATH);
  }

  public static void main(String[] args) {
    Main solution = new Main();

    System.out.println(solution.solve());
  }

  private int solve(){
    int instructionsCount = 0;

    for(String barcode : barcodes) {
      int minPeriod = findMinPeriod(barcode);
      instructionsCount += minPeriod;
    }

    return instructionsCount;
  }

  private int findMinPeriod(String barcode) {
    for (int period = 1; period < barcode.length(); period++) {
      if(canBePrintedWithPeriodOf(barcode, period)){
        return period;
      }
    }
    return barcode.length();
  }

  private boolean canBePrintedWithPeriodOf(String barcode, int period) {
    List<String> chunks = split(barcode, period);
    return areChunksEqual(chunks);
  }

  private List<String> split(String barcode, int chunkLength) {
    List<String> results = new ArrayList<>();
    int length = barcode.length();

    for (int i = 0; i < length; i += chunkLength) {
      results.add(barcode.substring(i, Math.min(length, i + chunkLength)));
    }

    return results;
  }

  private boolean areChunksEqual(List<String> chunks) {
    int chunkLength = chunks.getFirst().length();
    for (int i = 0; i < chunkLength; i++) {
      char seen = WILDCARD;
      for (String chunk : chunks) {
        char current = i < chunk.length() ? chunk.charAt(i) : WILDCARD;
        if(current != WILDCARD){
          if(seen == WILDCARD) {
            seen = current;
          } else if (seen != current){
            return false;
          }
        }
      }
    }
    return true;
  }


}
