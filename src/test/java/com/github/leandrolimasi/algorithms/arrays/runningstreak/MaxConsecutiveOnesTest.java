package com.github.leandrolimasi.algorithms.arrays.runningstreak;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Pattern: <b>Single-pass running-streak tracking</b>.
 *
 * <p>{@link MaxConsecutiveOnes#findMaxConsecutiveOnes(int[])} never needs to locate where each
 * run of 1's begins and ends ahead of time - it just extends a running counter while walking
 * through 1's and resets it the instant a 0 appears, keeping a separate running maximum that
 * survives those resets.
 *
 * <p>Learning point: "longest run of X" problems over a single array rarely need two passes (one
 * to find run boundaries, one to measure them) - a single pass with a running counter plus a
 * running maximum captures both at once.
 */
public class MaxConsecutiveOnesTest {

  private MaxConsecutiveOnes maxConsecutiveOnes = new MaxConsecutiveOnes();

  @Test
  @DisplayName("Given example 1: the longest run sits at the end of the array")
  public void testCase1() {
    assertEquals(3, maxConsecutiveOnes.findMaxConsecutiveOnes(new int[] {1, 1, 0, 1, 1, 1}));
  }

  @Test
  @DisplayName("Given example 2: two equal-length runs separated by zeros")
  public void testCase2() {
    assertEquals(2, maxConsecutiveOnes.findMaxConsecutiveOnes(new int[] {1, 0, 1, 1, 0, 1}));
  }

  @Test
  @DisplayName("Every element is 1: the whole array is one unbroken run")
  public void testCase3() {
    assertEquals(4, maxConsecutiveOnes.findMaxConsecutiveOnes(new int[] {1, 1, 1, 1}));
  }

  @Test
  @DisplayName("Every element is 0: there's no run of 1's at all")
  public void testCase4() {
    assertEquals(0, maxConsecutiveOnes.findMaxConsecutiveOnes(new int[] {0, 0, 0}));
  }

  @Test
  @DisplayName("A later run of 1's is longer than an earlier one, so the max updates again")
  public void testCase5() {
    assertEquals(
        3, maxConsecutiveOnes.findMaxConsecutiveOnes(new int[] {0, 1, 1, 0, 1, 1, 1}));
  }
}
