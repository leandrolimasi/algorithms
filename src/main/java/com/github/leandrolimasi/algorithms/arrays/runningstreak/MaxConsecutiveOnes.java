package com.github.leandrolimasi.algorithms.arrays.runningstreak;

/**
 * Given a binary array {@code nums}, return the maximum number of consecutive 1's in the array.
 *
 * <h2>UMPIRE</h2>
 *
 * <p><b>Understand:</b> only the length of each unbroken run of 1's matters, not where it starts
 * or ends. A single 0 breaks a run completely - there's no partial credit for "almost
 * consecutive."
 *
 * <p><b>Match:</b> Arrays -&gt; <b>single-pass running-streak tracking</b>, the same family as
 * tracking a running best-so-far ({@code BestTimeToBuyAndSellStock}, {@code MajorityElement}):
 * instead of re-scanning to find where each run of 1's starts and ends, maintain the length of
 * the run currently being walked through, and separately remember the longest one seen so far.
 *
 * <p><b>Plan:</b> keep {@code currentCount} (the length of the run of 1's ending at the current
 * position) and {@code maxCount} (the best run length found so far), both starting at 0. For each
 * element: if it's a 1, extend the current run (increment {@code currentCount}) and update {@code
 * maxCount} if this run is now the longest seen; if it's a 0, the run is broken, so reset {@code
 * currentCount} back to 0.
 *
 * <p><b>Implement:</b> see {@link #findMaxConsecutiveOnes(int[])} below.
 *
 * <p><b>Review:</b> exercised by {@code MaxConsecutiveOnesTest}, covering both given examples, an
 * array of all 1's, an array of all 0's, and an array where a later run of 1's is longer than an
 * earlier one, confirming the max isn't locked in by whichever run happens to come first.
 *
 * <p><b>Evaluate:</b> Time O(n) &mdash; a single pass over {@code nums}. Space O(1) extra.
 */
public class MaxConsecutiveOnes {

  public int findMaxConsecutiveOnes(int[] nums) {
    int currentCount = 0;
    int maxCount = 0;

    for (int num : nums) {
      // Step 1: a 1 extends the run currently being walked through, and may set
      // a new best-so-far.
      if (num == 1) {
        currentCount++;
        maxCount = Math.max(maxCount, currentCount);
      } else {
        // Step 2: a 0 breaks the run completely - reset it, but maxCount survives.
        currentCount = 0;
      }
    }

    return maxCount;
  }
}
