package com.ramana.dsa.problems;

import java.util.Arrays;

/**
 * Dynamic Programming problems (1D, 2D, Knapsack, and Binary-Search-optimized LIS).
 */
public final class DynamicProgrammingProblems {

    private DynamicProgrammingProblems() {
    }

    /**
     * LeetCode 198 - House Robber (Space-optimized 1D DP).
     * Time: O(n), Space: O(1).
     */
    public static int rob(int[] nums) {
        int prevTwo = 0;
        int prevOne = 0;
        for (int value : nums) {
            int current = Math.max(prevOne, prevTwo + value);
            prevTwo = prevOne;
            prevOne = current;
        }
        return prevOne;
    }

    /**
     * LeetCode 322 - Coin Change (Minimum coins to form {@code amount}).
     * Time: O(amount * coins.length), Space: O(amount).
     */
    public static int coinChange(int[] coins, int amount) {
        int sentinel = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, sentinel);
        dp[0] = 0;

        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a) {
                    dp[a] = Math.min(dp[a], dp[a - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    /**
     * LeetCode 300 - Longest Increasing Subsequence (Patience Sorting + Binary Search).
     * Time: O(n log n), Space: O(n).
     */
    public static int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;
        for (int num : nums) {
            int pos = Arrays.binarySearch(tails, 0, size, num);
            if (pos < 0) {
                pos = -(pos + 1);
            }
            tails[pos] = num;
            if (pos == size) {
                size++;
            }
        }
        return size;
    }

    /**
     * LeetCode 1143 - Longest Common Subsequence.
     * Time: O(m * n), Space: O(m * n).
     */
    public static int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }

    /**
     * LeetCode 416 - Partition Equal Subset Sum (0/1 Knapsack DP).
     * Time: O(n * target), Space: O(target).
     */
    public static boolean canPartition(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        if ((total & 1) != 0) {
            return false;
        }
        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int num : nums) {
            for (int sum = target; sum >= num; sum--) {
                dp[sum] = dp[sum] || dp[sum - num];
            }
        }
        return dp[target];
    }

    /**
     * LeetCode 72 - Edit Distance (Levenshtein distance via 2D DP).
     * Time: O(m * n), Space: O(m * n).
     */
    public static int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(
                            dp[i - 1][j - 1],
                            Math.min(dp[i - 1][j], dp[i][j - 1])
                    );
                }
            }
        }
        return dp[m][n];
    }

    /**
     * LeetCode 213 - House Robber II (Circular houses).
     * Time: O(n), Space: O(1).
     */
    public static int robCircular(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }
        return Math.max(robRange(nums, 0, nums.length - 2), robRange(nums, 1, nums.length - 1));
    }

    private static int robRange(int[] nums, int start, int end) {
        int prevTwo = 0;
        int prevOne = 0;
        for (int i = start; i <= end; i++) {
            int current = Math.max(prevOne, prevTwo + nums[i]);
            prevTwo = prevOne;
            prevOne = current;
        }
        return prevOne;
    }

    /**
     * LeetCode 62 - Unique Paths (Space-optimized 1D DP).
     * Time: O(m * n), Space: O(n).
     */
    public static int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                dp[c] += dp[c - 1];
            }
        }
        return dp[n - 1];
    }

    /**
     * LeetCode 64 - Minimum Path Sum (Space-optimized 1D DP).
     * Time: O(R * C), Space: O(C).
     */
    public static int minPathSum(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[] dp = new int[cols];
        dp[0] = grid[0][0];
        for (int c = 1; c < cols; c++) {
            dp[c] = dp[c - 1] + grid[0][c];
        }
        for (int r = 1; r < rows; r++) {
            dp[0] += grid[r][0];
            for (int c = 1; c < cols; c++) {
                dp[c] = grid[r][c] + Math.min(dp[c], dp[c - 1]);
            }
        }
        return dp[cols - 1];
    }

    /**
     * LeetCode 516 - Longest Palindromic Subsequence.
     * Time: O(n^2), Space: O(n^2).
     */
    public static int longestPalindromeSubseq(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        return longestCommonSubsequence(s, reversed);
    }

    /**
     * LeetCode 121 - Best Time to Buy and Sell Stock (Single transaction).
     * Time: O(n), Space: O(1).
     */
    public static int maxProfitSingle(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int best = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            best = Math.max(best, price - minPrice);
        }
        return best;
    }

    /**
     * LeetCode 123 - Best Time to Buy and Sell Stock III (At most 2 transactions).
     * Time: O(n), Space: O(1).
     */
    public static int maxProfitTwoTransactions(int[] prices) {
        int buy1 = Integer.MIN_VALUE;
        int sell1 = 0;
        int buy2 = Integer.MIN_VALUE;
        int sell2 = 0;
        for (int price : prices) {
            buy1 = Math.max(buy1, -price);
            sell1 = Math.max(sell1, buy1 + price);
            buy2 = Math.max(buy2, sell1 - price);
            sell2 = Math.max(sell2, buy2 + price);
        }
        return sell2;
    }

    /**
     * LeetCode 70 - Climbing Stairs.
     * Time: O(n), Space: O(1).
     */
    public static int climbStairs(int n) {
        if (n <= 2) return n;
        int a = 1, b = 2;
        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    /**
     * LeetCode 746 - Min Cost Climbing Stairs.
     * Time: O(n), Space: O(1).
     */
    public static int minCostClimbingStairs(int[] cost) {
        int prevTwo = 0, prevOne = 0;
        for (int i = 2; i <= cost.length; i++) {
            int curr = Math.min(prevOne + cost[i - 1], prevTwo + cost[i - 2]);
            prevTwo = prevOne;
            prevOne = curr;
        }
        return prevOne;
    }

    /**
     * LeetCode 63 - Unique Paths II (Grid with obstacles).
     * Time: O(R * C), Space: O(C).
     */
    public static int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int cols = obstacleGrid[0].length;
        int[] dp = new int[cols];
        dp[0] = 1;
        for (int[] row : obstacleGrid) {
            for (int c = 0; c < cols; c++) {
                if (row[c] == 1) dp[c] = 0;
                else if (c > 0) dp[c] += dp[c - 1];
            }
        }
        return dp[cols - 1];
    }

    /**
     * LeetCode 120 - Triangle (Minimum Path Sum from top to bottom).
     * Time: O(n^2), Space: O(n).
     */
    public static int minimumTotalTriangle(java.util.List<java.util.List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n + 1];
        for (int r = n - 1; r >= 0; r--) {
            java.util.List<Integer> row = triangle.get(r);
            for (int c = 0; c < row.size(); c++) {
                dp[c] = row.get(c) + Math.min(dp[c], dp[c + 1]);
            }
        }
        return dp[0];
    }

    /**
     * LeetCode 931 - Minimum Falling Path Sum.
     * Time: O(R * C), Space: O(C).
     */
    public static int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int[] dp = matrix[0].clone();
        for (int r = 1; r < n; r++) {
            int[] next = new int[n];
            for (int c = 0; c < n; c++) {
                int bestPrev = dp[c];
                if (c > 0) bestPrev = Math.min(bestPrev, dp[c - 1]);
                if (c + 1 < n) bestPrev = Math.min(bestPrev, dp[c + 1]);
                next[c] = matrix[r][c] + bestPrev;
            }
            dp = next;
        }
        int ans = Integer.MAX_VALUE;
        for (int v : dp) ans = Math.min(ans, v);
        return ans;
    }

    /**
     * LeetCode 152 - Maximum Product Subarray.
     * Time: O(n), Space: O(1).
     */
    public static int maxProductSubarray(int[] nums) {
        int maxSoFar = nums[0], minSoFar = nums[0], best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            if (x < 0) {
                int tmp = maxSoFar;
                maxSoFar = minSoFar;
                minSoFar = tmp;
            }
            maxSoFar = Math.max(x, maxSoFar * x);
            minSoFar = Math.min(x, minSoFar * x);
            best = Math.max(best, maxSoFar);
        }
        return best;
    }

    /**
     * LeetCode 918 - Maximum Sum Circular Subarray.
     * Time: O(n), Space: O(1).
     */
    public static int maxSubarraySumCircular(int[] nums) {
        int total = 0, currMax = 0, maxSum = nums[0], currMin = 0, minSum = nums[0];
        for (int x : nums) {
            currMax = Math.max(x, currMax + x);
            maxSum = Math.max(maxSum, currMax);
            currMin = Math.min(x, currMin + x);
            minSum = Math.min(minSum, currMin);
            total += x;
        }
        return maxSum > 0 ? Math.max(maxSum, total - minSum) : maxSum;
    }

    /**
     * LeetCode 494 - Target Sum (Subset sum transformation).
     * Time: O(n * subsetSum), Space: O(subsetSum).
     */
    public static int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int num : nums) total += num;
        if (Math.abs(target) > total || ((total + target) & 1) != 0) return 0;
        int subset = (total + target) / 2;
        int[] dp = new int[subset + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int s = subset; s >= num; s--) {
                dp[s] += dp[s - num];
            }
        }
        return dp[subset];
    }

    /**
     * LeetCode 1312 - Minimum Insertion Steps to Make a String Palindrome.
     * Time: O(n^2), Space: O(n^2).
     */
    public static int minInsertionsForPalindrome(String s) {
        return s.length() - longestPalindromeSubseq(s);
    }

    /**
     * LeetCode 32 - Longest Valid Parentheses (Stack-based O(n) pass).
     * Time: O(n), Space: O(n).
     */
    public static int longestValidParentheses(String s) {
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
        stack.push(-1);
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) stack.push(i);
                else best = Math.max(best, i - stack.peek());
            }
        }
        return best;
    }

    /**
     * LeetCode 122 - Best Time to Buy and Sell Stock II (Unlimited transactions).
     * Time: O(n), Space: O(1).
     */
    public static int maxProfitUnlimited(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) profit += prices[i] - prices[i - 1];
        }
        return profit;
    }

    /**
     * LeetCode 188 - Best Time to Buy and Sell Stock IV (At most k transactions).
     * Time: O(n * k), Space: O(k).
     */
    public static int maxProfitKTransactions(int k, int[] prices) {
        if (k == 0 || prices.length <= 1) return 0;
        if (k >= prices.length / 2) return maxProfitUnlimited(prices);
        int[] buy = new int[k];
        int[] sell = new int[k];
        Arrays.fill(buy, Integer.MIN_VALUE);
        for (int price : prices) {
            for (int t = 0; t < k; t++) {
                int prevProfit = (t == 0) ? 0 : sell[t - 1];
                buy[t] = Math.max(buy[t], prevProfit - price);
                sell[t] = Math.max(sell[t], buy[t] + price);
            }
        }
        return sell[k - 1];
    }

    /**
     * LeetCode 2140 - Solving Questions With Brainpower (Reverse 1D DP).
     * Time: O(n), Space: O(n).
     */
    public static long mostPoints(int[][] questions) {
        int n = questions.length;
        long[] dp = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            int nextIdx = Math.min(n, i + questions[i][1] + 1);
            long take = questions[i][0] + dp[nextIdx];
            long skip = dp[i + 1];
            dp[i] = Math.max(take, skip);
        }
        return dp[0];
    }

    /**
     * LeetCode 552 - Student Attendance Record II (State-compressed DP modulo 10^9 + 7).
     * Time: O(n), Space: O(1).
     */
    public static int checkAttendanceRecord(int n) {
        final int mod = 1_000_000_007;
        long[][] dp = new long[2][3]; // [absences 0..1][trailing lates 0..2]
        dp[0][0] = 1;
        for (int day = 0; day < n; day++) {
            long[][] next = new long[2][3];
            for (int a = 0; a <= 1; a++) {
                for (int l = 0; l <= 2; l++) {
                    long ways = dp[a][l];
                    if (ways == 0) continue;
                    // Present -> resets late streak
                    next[a][0] = (next[a][0] + ways) % mod;
                    // Absent -> allowed if a == 0
                    if (a == 0) next[1][0] = (next[1][0] + ways) % mod;
                    // Late -> allowed if l < 2
                    if (l < 2) next[a][l + 1] = (next[a][l + 1] + ways) % mod;
                }
            }
            dp = next;
        }
        long total = 0;
        for (int a = 0; a <= 1; a++) {
            for (int l = 0; l <= 2; l++) {
                total = (total + dp[a][l]) % mod;
            }
        }
        return (int) total;
    }
}
