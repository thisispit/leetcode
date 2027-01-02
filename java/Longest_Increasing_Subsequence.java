/**
 * LeetCode #300 - Longest Increasing Subsequence
 * Difficulty: Medium
 *
 * Problem:
 * Given an integer array nums, return the length of the longest strictly
 * increasing subsequence.
 *
 * Example 1:
 *   Input: nums = [10,9,2,5,3,7,101,18]
 *   Output: 4
 *   Explanation: The longest increasing subsequence is [2,3,7,101] (also
 *   [2,3,7,18]), therefore the length is 4.
 *
 * Example 2:
 *   Input: nums = [0,1,0,3,2,3]
 *   Output: 4
 *   Explanation: The longest strictly increasing subsequence is
 *   [0,1,2,3].
 *
 * Example 3:
 *   Input: nums = [7,7,7,7,7,7,7]
 *   Output: 1
 *   Explanation: Only one 7 can be picked because the sequence must be
 *   strictly increasing.
 *
 * Approach: Patience sorting with binary search (O(n log n))
 * - Keep an array `tails` where tails[i] is the smallest possible tail of a
 *   strictly increasing subsequence of length i + 1 seen so far.
 * - `tails` is always sorted, so for each number we binary search the first
 *   position where tails[pos] >= num (lower_bound).
 * - If such a position exists we replace tails[pos] with num (a smaller tail
 *   gives more room for future numbers); otherwise we append num, which grows
 *   the best length by one.
 * - The length of `tails` at the end is the answer.
 *
 * Time Complexity : O(n log n)  n binary searches, each over the tails array
 * Space Complexity: O(n)        the tails array, at most n elements
 */
import java.util.Arrays;

public class Longest_Increasing_Subsequence {

    // ── Solution ──────────────────────────────────────────────────────────────
    /**
     * Returns the length of the longest strictly increasing subsequence.
     *
     * @param nums input array
     * @return length of the longest strictly increasing subsequence
     */
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int len = 0; // number of valid entries currently in tails

        for (int num : nums) {
            // Binary search for the first index with tails[index] >= num.
            int lo = 0, hi = len;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails[mid] < num) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }

            // Replace the first element >= num, or extend the sequence.
            tails[lo] = num;
            if (lo == len) {
                len++;
            }
        }

        return len;
    }

    // ── Driver ────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        Longest_Increasing_Subsequence sol = new Longest_Increasing_Subsequence();

        // Example 1: expected 4
        System.out.println("Example 1: "
                + sol.lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));

        // Example 2: expected 4
        System.out.println("Example 2: "
                + sol.lengthOfLIS(new int[]{0, 1, 0, 3, 2, 3}));

        // Example 3: expected 1
        System.out.println("Example 3: "
                + sol.lengthOfLIS(new int[]{7, 7, 7, 7, 7, 7, 7}));

        // Edge case: single element -> expected 1
        System.out.println("Example 4: " + sol.lengthOfLIS(new int[]{5}));

        // Edge case: strictly decreasing -> expected 1
        System.out.println("Example 5: "
                + sol.lengthOfLIS(new int[]{9, 8, 7, 6, 5}));

        // Edge case: strictly increasing -> expected 6
        System.out.println("Example 6: "
                + sol.lengthOfLIS(new int[]{1, 2, 3, 4, 5, 6}));

        // Cross-check against the O(n^2) DP on a random array.
        int[] random = {3, 4, -1, 0, 6, 2, 3};
        System.out.println("Random: " + sol.lengthOfLIS(random)
                + " (DP says " + dpLengthOfLIS(random)
                + ", expected " + dpLengthOfLIS(random) + ")");
    }

    /** O(n^2) DP reference used only to cross-check the fast solution. */
    private static int dpLengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int best = 1;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            best = Math.max(best, dp[i]);
        }
        return best;
    }
}
