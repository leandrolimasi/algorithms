package com.github.leandrolimasi.algorithms.arrays.counting;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * Pattern: <b>Counting via a bound-capped bucket array, extended with a prefix sum</b>.
 *
 * <p>{@link HowManyNumbersAreSmallerThanCurrentNumber#smallerNumbersThanCurrent(int[])} never
 * compares elements pairwise - it tallies how many times each possible value occurs (bounded to
 * a small fixed range, as in {@code HIndex} and {@code SetMismatch}), then folds those tallies
 * into running totals so "how many values are {@code <=} v" becomes an O(1) lookup per element,
 * instead of an O(n) scan.
 *
 * <p>Learning point: "count how many other elements satisfy some ordering relation" over a
 * bounded value range is a strong signal for counting-sort-style bucketing plus a prefix sum,
 * turning an O(n^2) pairwise comparison into O(n + k), where {@code k} is the value range.
 */
public class HowManyNumbersAreSmallerThanCurrentNumberTest {

  private HowManyNumbersAreSmallerThanCurrentNumber howManyNumbersAreSmallerThanCurrentNumber =
      new HowManyNumbersAreSmallerThanCurrentNumber();

  @Test
  @DisplayName("Given example 1: a mix of distinct and repeated values")
  public void testCase1() {
    assertArrayEquals(
        new int[] {4, 0, 1, 1, 3},
        howManyNumbersAreSmallerThanCurrentNumber.smallerNumbersThanCurrent(
            new int[] {8, 1, 2, 2, 3}));
  }

  @Test
  @DisplayName("Given example 2: all distinct values")
  public void testCase2() {
    assertArrayEquals(
        new int[] {2, 1, 0, 3},
        howManyNumbersAreSmallerThanCurrentNumber.smallerNumbersThanCurrent(
            new int[] {6, 5, 4, 8}));
  }

  @Test
  @DisplayName("Given example 3: every value is identical, so every answer is 0")
  public void testCase3() {
    assertArrayEquals(
        new int[] {0, 0, 0, 0},
        howManyNumbersAreSmallerThanCurrentNumber.smallerNumbersThanCurrent(
            new int[] {7, 7, 7, 7}));
  }

  @Test
  @DisplayName("Array containing 0: nothing can be smaller than the smallest possible value")
  public void testCase4() {
    assertArrayEquals(
        new int[] {0, 2, 0, 3},
        howManyNumbersAreSmallerThanCurrentNumber.smallerNumbersThanCurrent(
            new int[] {0, 2, 0, 3}));
  }

  @Test
  @DisplayName("Strictly increasing values confirm the prefix-sum relationship generalizes")
  public void testCase5() {
    assertArrayEquals(
        new int[] {0, 1, 2, 3},
        howManyNumbersAreSmallerThanCurrentNumber.smallerNumbersThanCurrent(
            new int[] {1, 2, 3, 4}));
  }
}
