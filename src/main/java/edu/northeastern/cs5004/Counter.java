package edu.northeastern.cs5004;

import java.util.Iterator;

class Counter implements Iterator<Integer> {

  private final int low;
  private final int high;
  private int current;

  /**
   * Creates a counter from {@code low} to {@code high} (inclusive).
   *
   * @param low  the initial value
   * @param high the final value, which must not be less than {@code low}
   */
  public Counter(int low, int high) {
    this.low = low;
    this.high = high;
    current = low;
  }

  @Override
  public boolean hasNext() {
    // TODO: Implement!
    return false;
  }

  @Override
  public Integer next() {
    // TODO: Implement!
    return 0;
  }

  public static void main(String[] args) {
    Counter counter = new Counter(1, 10);
    while (counter.hasNext()) {
      System.out.println(counter.next());
    }
    // counter.next();
  }
}
