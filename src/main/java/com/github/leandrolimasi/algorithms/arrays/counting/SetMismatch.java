package com.github.leandrolimasi.algorithms.arrays.counting;

/**
 * A set originally contained every integer from 1 to {@code n}, but one number got duplicated
 * onto another, causing that other number to be lost entirely. Given {@code nums}, the array
 * representing the set's current (corrupted) contents, return {@code [duplicate, missing]}: the
 * number that now appears twice, and the number that's now entirely absent.
 *
 * <h2>UMPIRE</h2>
 *
 * <p><b>Understand:</b> exactly one value in {@code 1..n} appears twice, and exactly one value
 * appears zero times; every other value appears exactly once, as it would in an uncorrupted set.
 *
 * <p><b>Match:</b> Arrays -&gt; <b>counting via a bound-capped bucket array</b>, the same family
 * of trick as {@code HIndex}: because every value in {@code nums} is already guaranteed to fall
 * within {@code 1..n}, there's no need for a general hash map or a sort - a fixed-size counts
 * array indexed directly by value is enough.
 *
 * <p><b>Plan:</b> build {@code counts[1..n]} by tallying how many times each value appears in
 * {@code nums}. Then scan every value from 1 to {@code n}: whichever value has a count of 2 is
 * the duplicate, and whichever has a count of 0 is the missing one.
 *
 * <p><b>Implement:</b> see {@link #findErrorNums(int[])} below.
 *
 * <p><b>Review:</b> exercised by {@code SetMismatchTest}, covering both given examples, a case
 * where the missing value is the smallest possible, a case where it's the largest, and a case
 * where the duplicate and missing values aren't adjacent to each other.
 *
 * <p><b>Evaluate:</b> Time O(n) &mdash; one pass to build the counts, one pass to scan them.
 * Space O(n) extra for the counts array.
 */
public class SetMismatch {

  public int[] findErrorNums(int[] nums) {
    int n = nums.length;
    int[] counts = new int[n + 1];

    // Step 1: tally how many times each value in 1..n actually appears.
    for (int num : nums) {
      counts[num]++;
    }

    // Step 2: in an uncorrupted set every count would be 1 - a count of 2 marks
    // the duplicate, a count of 0 marks the value that got overwritten.
    int duplicate = -1;
    int missing = -1;
    for (int value = 1; value <= n; value++) {
      if (counts[value] == 2) {
        duplicate = value;
      } else if (counts[value] == 0) {
        missing = value;
      }
    }

    return new int[] {duplicate, missing};
  }
}
