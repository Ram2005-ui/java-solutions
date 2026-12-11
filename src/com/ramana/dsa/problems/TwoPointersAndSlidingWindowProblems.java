package com.ramana.dsa.problems;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Two Pointers and Sliding Window DSA problems.
 */
public final class TwoPointersAndSlidingWindowProblems {

    private TwoPointersAndSlidingWindowProblems() {
    }

    /**
     * LeetCode 11 - Container With Most Water.
     * Time: O(n), Space: O(1).
     */
    public static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int best = 0;
        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            best = Math.max(best, width * minHeight);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return best;
    }

    /**
     * LeetCode 15 - 3Sum (all unique triplets summing to zero).
     * Time: O(n^2), Space: O(1) excluding output.
     */
    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            if (nums[i] > 0) {
                break;
            }
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(List.of(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    /**
     * LeetCode 3 - Longest Substring Without Repeating Characters.
     * Time: O(n), Space: O(min(n, alphabet)).
     */
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (lastSeen.containsKey(ch)) {
                left = Math.max(left, lastSeen.get(ch) + 1);
            }
            lastSeen.put(ch, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    /**
     * LeetCode 209 - Minimum Size Subarray Sum (>= target).
     * Time: O(n), Space: O(1).
     */
    public static int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int windowSum = 0;
        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {
            windowSum += nums[right];
            while (windowSum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                windowSum -= nums[left++];
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    /**
     * LeetCode 42 - Trapping Rain Water (Two Pointers).
     * Time: O(n), Space: O(1).
     */
    public static int trapRainWater(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] <= height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }
        return water;
    }

    /**
     * LeetCode 239 - Sliding Window Maximum (Monotonic Decreasing Deque).
     * Time: O(n), Space: O(k).
     */
    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }

    /**
     * LeetCode 167 - Two Sum II - Input Array Is Sorted (1-indexed result).
     * Time: O(n), Space: O(1).
     */
    public static int[] twoSumSorted(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[0];
    }

    /**
     * LeetCode 18 - 4Sum (all unique quadruplets summing to target).
     * Time: O(n^3), Space: O(1) excluding output.
     */
    public static List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;
                int left = j + 1;
                int right = n - 1;
                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == target) {
                        result.add(List.of(nums[i], nums[j], nums[left], nums[right]));
                        left++;
                        right--;
                        while (left < right && nums[left] == nums[left - 1]) left++;
                        while (left < right && nums[right] == nums[right + 1]) right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return result;
    }

    /**
     * LeetCode 1004 - Max Consecutive Ones III (at most k flips).
     * Time: O(n), Space: O(1).
     */
    public static int longestOnes(int[] nums, int k) {
        int left = 0;
        int zeros = 0;
        int best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeros++;
            while (zeros > k) {
                if (nums[left++] == 0) zeros--;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    /**
     * LeetCode 904 - Fruit Into Baskets (Longest subarray with at most 2 distinct types).
     * Time: O(n), Space: O(1).
     */
    public static int totalFruit(int[] fruits) {
        Map<Integer, Integer> counts = new HashMap<>();
        int left = 0;
        int best = 0;
        for (int right = 0; right < fruits.length; right++) {
            counts.merge(fruits[right], 1, Integer::sum);
            while (counts.size() > 2) {
                int f = fruits[left++];
                int remaining = counts.get(f) - 1;
                if (remaining == 0) counts.remove(f);
                else counts.put(f, remaining);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    /**
     * LeetCode 1438 - Longest Continuous Subarray With Absolute Diff <= Limit.
     * Uses two monotonic deques (max and min) over the sliding window.
     * Time: O(n), Space: O(n).
     */
    public static int longestSubarrayWithinLimit(int[] nums, int limit) {
        Deque<Integer> maxDq = new ArrayDeque<>();
        Deque<Integer> minDq = new ArrayDeque<>();
        int left = 0;
        int best = 0;

        for (int right = 0; right < nums.length; right++) {
            while (!maxDq.isEmpty() && nums[maxDq.peekLast()] < nums[right]) maxDq.pollLast();
            while (!minDq.isEmpty() && nums[minDq.peekLast()] > nums[right]) minDq.pollLast();
            maxDq.offerLast(right);
            minDq.offerLast(right);

            while (nums[maxDq.peekFirst()] - nums[minDq.peekFirst()] > limit) {
                if (maxDq.peekFirst() == left) maxDq.pollFirst();
                if (minDq.peekFirst() == left) minDq.pollFirst();
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    /**
     * LeetCode 1248 - Count Number of Nice Subarrays (exactly k odd numbers).
     * Time: O(n), Space: O(1).
     */
    public static int numberOfNiceSubarrays(int[] nums, int k) {
        return atMostKOdds(nums, k) - atMostKOdds(nums, k - 1);
    }

    private static int atMostKOdds(int[] nums, int k) {
        if (k < 0) return 0;
        int left = 0, odds = 0, total = 0;
        for (int right = 0; right < nums.length; right++) {
            odds += (nums[right] & 1);
            while (odds > k) {
                odds -= (nums[left++] & 1);
            }
            total += right - left + 1;
        }
        return total;
    }

    /**
     * LeetCode 992 - Subarrays with K Different Integers.
     * Time: O(n), Space: O(n).
     */
    public static int subarraysWithKDistinct(int[] nums, int k) {
        return atMostKDistinct(nums, k) - atMostKDistinct(nums, k - 1);
    }

    private static int atMostKDistinct(int[] nums, int k) {
        if (k <= 0) return 0;
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int total = 0;
        for (int right = 0; right < nums.length; right++) {
            freq.merge(nums[right], 1, Integer::sum);
            while (freq.size() > k) {
                int val = nums[left++];
                int rem = freq.get(val) - 1;
                if (rem == 0) freq.remove(val);
                else freq.put(val, rem);
            }
            total += right - left + 1;
        }
        return total;
    }
}
