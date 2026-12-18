package com.github.leandrolimasi.algorithms.arrays.counting;

/**
 * Given the array {@code nums}, for each {@code nums[i]} find how many numbers in the array are
 * smaller than it. That is, for each {@code nums[i]}, count the number of valid {@code j}'s such
 * that {@code j != i} and {@code nums[j] < nums[i]}. Return the answers in an array.
 *
 * <h2>UMPIRE</h2>
 *
 * <p><b>Understand:</b> "how many are smaller" only depends on a value's own magnitude, not on
 * where it (or anything else) sits in the array - two equal values always get the same answer,
 * and that answer is really a question about the whole array's value distribution, not about
 * individual index pairs.
 *
 * <p><b>Match:</b> comparing every pair of elements is O(n^2) -&gt; <b>counting via a
 * bound-capped bucket array, extended with a prefix sum</b> - the same family as {@code HIndex}
 * and {@code SetMismatch}, since every value is guaranteed to fall within a small fixed range (0
 * to 100). Tallying occurrences per value turns "how many numbers equal v" into an O(1) lookup;
 * turning those tallies into running totals turns "how many numbers are <code>&lt;= v</code>"
 * into an O(1) lookup too - and "strictly smaller than v" is just that same lookup one slot
 * earlier.
 *
 * <p><b>Plan:</b> build {@code counts[0..100]} by tallying how many times each value appears in
 * {@code nums}. Convert {@code counts} into prefix sums in place, so {@code counts[v]} now means
 * "how many elements of {@code nums} are {@code <= v}". Then for each element: if its value is 0,
 * nothing can be strictly smaller, so the answer is 0; otherwise the answer is {@code
 * counts[value - 1]} - everything counted as "{@code <=} value - 1" is exactly everything
 * strictly less than {@code value}.
 *
 * <p><b>Implement:</b> see {@link #smallerNumbersThanCurrent(int[])} below.
 *
 * <p><b>Review:</b> exercised by {@code HowManyNumbersAreSmallerThanCurrentNumberTest}, covering
 * both given examples, an array of all-identical values (every answer is 0), an array containing
 * 0 (exercising the special case with no possible smaller value), and a strictly increasing
 * array to confirm the prefix-sum relationship generalizes.
 *
 * <p><b>Evaluate:</b> Time O(n + k) &mdash; one pass to tally {@code nums} (O(n)), one pass to
 * build prefix sums over the fixed value range (O(k), with {@code k = 101} here), one pass to
 * answer each element (O(n)) - versus O(n^2) for comparing every pair directly. Space O(k) extra
 * for the bucket array, plus O(n) for the returned result array.
 */
public class HowManyNumbersAreSmallerThanCurrentNumber {

  public int[] smallerNumbersThanCurrent(int[] nums) {
    int[] counts = new int[101];

    // Step 1: tally how many times each value 0..100 occurs in nums.
    for (int num : nums) {
      counts[num]++;
    }

    // Step 2: fold the tallies into running totals, so counts[v] now means
    // "how many elements of nums are <= v".
    for (int value = 1; value <= 100; value++) {
      counts[value] += counts[value - 1];
    }

    // Step 3: "strictly smaller than value" is "<= value - 1"; 0 has no
    // possible smaller value, so its answer is always 0.
    int[] result = new int[nums.length];
    for (int i = 0; i < nums.length; i++) {
      result[i] = nums[i] == 0 ? 0 : counts[nums[i] - 1];
    }

    return result;
  }
}
