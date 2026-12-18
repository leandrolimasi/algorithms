package com.github.leandrolimasi.algorithms.arrays.counting;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * Pattern: <b>Counting via a bound-capped bucket array</b>.
 *
 * <p>{@link SetMismatch#findErrorNums(int[])} relies on every value in {@code nums} already
 * being confined to {@code 1..n} by the problem's own setup, so a fixed-size counts array can
 * tally every value directly by index - no hash map or sort needed, the same trick used by
 * {@code HIndex} to turn a bounded-range counting problem into a simple two-pass scan.
 *
 * <p>Learning point: whenever a problem guarantees every value falls within a small, known
 * range tied to the input's own size, counting into an array indexed by value is almost always
 * simpler and faster than reaching for a general-purpose hash set or sort.
 */
public class SetMismatchTest {

  private SetMismatch setMismatch = new SetMismatch();

  @Test
  @DisplayName("Given example 1: duplicate and missing are adjacent values")
  public void testCase1() {
    assertArrayEquals(new int[] {2, 3}, setMismatch.findErrorNums(new int[] {1, 2, 2, 4}));
  }

  @Test
  @DisplayName("Given example 2: the smallest possible set, n = 2")
  public void testCase2() {
    assertArrayEquals(new int[] {1, 2}, setMismatch.findErrorNums(new int[] {1, 1}));
  }

  @Test
  @DisplayName("The missing value is the smallest possible value, 1")
  public void testCase3() {
    assertArrayEquals(new int[] {2, 1}, setMismatch.findErrorNums(new int[] {2, 2, 3, 4}));
  }

  @Test
  @DisplayName("The missing value is the largest possible value, n")
  public void testCase4() {
    assertArrayEquals(new int[] {3, 4}, setMismatch.findErrorNums(new int[] {1, 2, 3, 3}));
  }

  @Test
  @DisplayName("Duplicate and missing values are far apart rather than adjacent")
  public void testCase5() {
    assertArrayEquals(new int[] {3, 1}, setMismatch.findErrorNums(new int[] {3, 2, 3, 4, 5}));
  }
}
