package com.ramana.dsa.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * Core Array, Prefix-Sum, Interval, and Hash Table problems.
 */
public final class ArrayAndHashingProblems {

    private ArrayAndHashingProblems() {
    }

    /**
     * LeetCode 1 - Two Sum.
     * Time: O(n), Space: O(n).
     */
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    /**
     * LeetCode 189 - Rotate Array in-place to the right by {@code k} steps.
     * Time: O(n), Space: O(1).
     */
    public static void rotateArray(int[] nums, int k) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        int steps = k % nums.length;
        if (steps == 0) {
            return;
        }
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, steps - 1);
        reverse(nums, steps, nums.length - 1);
    }

    private static void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left++] = nums[right];
            nums[right--] = temp;
        }
    }

    /**
     * LeetCode 2351 - First Letter to Appear Twice.
     * Time: O(n), Space: O(1) bitmask for lowercase English letters.
     */
    public static char firstRepeatedCharacter(String s) {
        int mask = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int bit = 1 << (ch - 'a');
            if ((mask & bit) != 0) {
                return ch;
            }
            mask |= bit;
        }
        throw new IllegalArgumentException("No repeated character found in input");
    }

    /**
     * LeetCode 238 - Product of Array Except Self (without division).
     * Time: O(n), Space: O(1) auxiliary space excluding output array.
     */
    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int prefix = 1;
        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix *= nums[i];
        }
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= nums[i];
        }
        return result;
    }

    /**
     * LeetCode 128 - Longest Consecutive Sequence.
     * Time: O(n), Space: O(n).
     */
    public static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int best = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int current = num;
                int streak = 1;
                while (set.contains(current + 1)) {
                    current++;
                    streak++;
                }
                best = Math.max(best, streak);
            }
        }
        return best;
    }

    /**
     * LeetCode 56 - Merge Overlapping Intervals.
     * Time: O(n log n), Space: O(n).
     */
    public static int[][] mergeIntervals(int[][] intervals) {
        if (intervals.length <= 1) {
            return intervals;
        }
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> merged = new ArrayList<>();
        int[] current = intervals[0].clone();
        merged.add(current);

        for (int i = 1; i < intervals.length; i++) {
            int[] next = intervals[i];
            if (next[0] <= current[1]) {
                current[1] = Math.max(current[1], next[1]);
            } else {
                current = next.clone();
                merged.add(current);
            }
        }
        return merged.toArray(new int[0][]);
    }

    /**
     * LeetCode 1941 - Check if All Characters Have Equal Number of Occurrences.
     * Time: O(n), Space: O(1) for lowercase English alphabet.
     */
    public static boolean areOccurrencesEqual(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        int expected = 0;
        for (int count : freq) {
            if (count > 0) {
                if (expected == 0) {
                    expected = count;
                } else if (count != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * LeetCode 1748 - Sum of Unique Elements.
     * Time: O(n), Space: O(n).
     */
    public static int sumOfUnique(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : nums) {
            counts.merge(num, 1, Integer::sum);
        }
        int sum = 0;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                sum += entry.getKey();
            }
        }
        return sum;
    }

    /**
     * LeetCode 53 - Maximum Subarray (Kadane's Algorithm).
     * Time: O(n), Space: O(1).
     */
    public static int maxSubArray(int[] nums) {
        int current = nums[0];
        int best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    /**
     * LeetCode 560 - Subarray Sum Equals K (Prefix Sum + Frequency Map).
     * Time: O(n), Space: O(n).
     */
    public static int subarraySumEqualsK(int[] nums, int k) {
        Map<Integer, Integer> prefixCounts = new HashMap<>();
        prefixCounts.put(0, 1);
        int prefixSum = 0;
        int total = 0;
        for (int num : nums) {
            prefixSum += num;
            total += prefixCounts.getOrDefault(prefixSum - k, 0);
            prefixCounts.merge(prefixSum, 1, Integer::sum);
        }
        return total;
    }

    /**
     * LeetCode 347 - Top K Frequent Elements (Bucket Sort).
     * Time: O(n), Space: O(n).
     */
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.merge(num, 1, Integer::sum);
        }

        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int count = entry.getValue();
            if (buckets[count] == null) {
                buckets[count] = new ArrayList<>();
            }
            buckets[count].add(entry.getKey());
        }

        int[] result = new int[k];
        int idx = 0;
        for (int count = buckets.length - 1; count >= 0 && idx < k; count--) {
            if (buckets[count] != null) {
                for (int val : buckets[count]) {
                    result[idx++] = val;
                    if (idx == k) {
                        break;
                    }
                }
            }
        }
        return result;
    }

    /**
     * LeetCode 215 - Kth Largest Element in an Array (Min-Heap of size k).
     * Time: O(n log k), Space: O(k).
     */
    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k + 1);
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    /**
     * LeetCode 54 - Spiral Matrix.
     * Time: O(R * C), Space: O(1) excluding output list.
     */
    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> order = new ArrayList<>();
        if (matrix == null || matrix.length == 0) {
            return order;
        }
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) {
                order.add(matrix[top][c]);
            }
            top++;
            for (int r = top; r <= bottom; r++) {
                order.add(matrix[r][right]);
            }
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    order.add(matrix[bottom][c]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    order.add(matrix[r][left]);
                }
                left++;
            }
        }
        return order;
    }

    /**
     * LeetCode 48 - Rotate Image 90 degrees clockwise in-place.
     * Time: O(n^2), Space: O(1).
     */
    public static void rotateMatrix90(int[][] matrix) {
        int n = matrix.length;
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                int tmp = matrix[r][c];
                matrix[r][c] = matrix[c][r];
                matrix[c][r] = tmp;
            }
        }
        for (int r = 0; r < n; r++) {
            reverse(matrix[r], 0, n - 1);
        }
    }

    /**
     * LeetCode 771 - Jewels and Stones.
     * Time: O(J + S), Space: O(1).
     */
    public static int numJewelsInStones(String jewels, String stones) {
        boolean[] isJewel = new boolean[128];
        for (int i = 0; i < jewels.length(); i++) {
            isJewel[jewels.charAt(i)] = true;
        }
        int count = 0;
        for (int i = 0; i < stones.length(); i++) {
            if (isJewel[stones.charAt(i)]) {
                count++;
            }
        }
        return count;
    }

    /**
     * LeetCode 1619 - Mean of Array After Removing Some Elements (top/bottom 5%).
     * Time: O(n log n), Space: O(1) after sort.
     */
    public static double trimMean(int[] arr) {
        int[] copy = arr.clone();
        Arrays.sort(copy);
        int trim = copy.length / 20;
        double sum = 0;
        for (int i = trim; i < copy.length - trim; i++) {
            sum += copy[i];
        }
        return sum / (copy.length - 2 * trim);
    }

    /**
     * LeetCode 2491 - Divide Players Into Teams of Equal Skill.
     * Time: O(n log n), Space: O(1) auxiliary.
     */
    public static long dividePlayers(int[] skill) {
        int[] copy = skill.clone();
        Arrays.sort(copy);
        int target = copy[0] + copy[copy.length - 1];
        long chemistry = 0;
        int left = 0;
        int right = copy.length - 1;
        while (left < right) {
            if (copy[left] + copy[right] != target) {
                return -1;
            }
            chemistry += (long) copy[left] * copy[right];
            left++;
            right--;
        }
        return chemistry;
    }

    /**
     * LeetCode 1679 - Max Number of K-Sum Pairs.
     * Time: O(n), Space: O(n).
     */
    public static int maxOperations(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        int ops = 0;
        for (int num : nums) {
            int complement = k - num;
            int available = counts.getOrDefault(complement, 0);
            if (available > 0) {
                ops++;
                counts.put(complement, available - 1);
            } else {
                counts.merge(num, 1, Integer::sum);
            }
        }
        return ops;
    }

    /**
     * LeetCode 453 - Minimum Moves to Equal Array Elements.
     * Incrementing n - 1 elements by 1 is equivalent to decrementing 1 element by 1.
     * Time: O(n), Space: O(1).
     */
    public static int minMovesToEqual(int[] nums) {
        int min = Integer.MAX_VALUE;
        for (int num : nums) {
            min = Math.min(min, num);
        }
        int moves = 0;
        for (int num : nums) {
            moves += num - min;
        }
        return moves;
    }

    /**
     * LeetCode 41 - First Missing Positive (Cyclic Index Placement).
     * Time: O(n), Space: O(1) in-place.
     */
    public static int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int targetIdx = nums[i] - 1;
                int tmp = nums[i];
                nums[i] = nums[targetIdx];
                nums[targetIdx] = tmp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }

    /**
     * LeetCode 73 - Set Matrix Zeroes in-place using first row/col markers.
     * Time: O(R * C), Space: O(1).
     */
    public static void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean firstColZero = false;

        for (int r = 0; r < rows; r++) {
            if (matrix[r][0] == 0) {
                firstColZero = true;
            }
            for (int c = 1; c < cols; c++) {
                if (matrix[r][c] == 0) {
                    matrix[r][0] = 0;
                    matrix[0][c] = 0;
                }
            }
        }

        for (int r = rows - 1; r >= 0; r--) {
            for (int c = cols - 1; c >= 1; c--) {
                if (matrix[r][0] == 0 || matrix[0][c] == 0) {
                    matrix[r][c] = 0;
                }
            }
            if (firstColZero) {
                matrix[r][0] = 0;
            }
        }
    }

    /**
     * LeetCode 75 - Sort Colors (Dutch National Flag three-way partitioning).
     * Time: O(n), Space: O(1).
     */
    public static void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low++, mid++);
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high--);
            }
        }
    }

    /**
     * LeetCode 525 - Contiguous Array (Longest subarray with equal 0s and 1s).
     * Time: O(n), Space: O(n).
     */
    public static int findMaxLength(int[] nums) {
        Map<Integer, Integer> firstSeen = new HashMap<>();
        firstSeen.put(0, -1);
        int balance = 0;
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            balance += (nums[i] == 1) ? 1 : -1;
            if (firstSeen.containsKey(balance)) {
                best = Math.max(best, i - firstSeen.get(balance));
            } else {
                firstSeen.put(balance, i);
            }
        }
        return best;
    }

    /**
     * LeetCode 974 - Subarray Sums Divisible by K.
     * Time: O(n), Space: O(k).
     */
    public static int subarraysDivByK(int[] nums, int k) {
        int[] modCount = new int[k];
        modCount[0] = 1;
        int prefixMod = 0;
        int total = 0;
        for (int num : nums) {
            prefixMod = ((prefixMod + num) % k + k) % k;
            total += modCount[prefixMod];
            modCount[prefixMod]++;
        }
        return total;
    }

    /**
     * LeetCode 169 - Majority Element (Boyer-Moore Voting Algorithm).
     * Time: O(n), Space: O(1).
     */
    public static int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }

    /**
     * LeetCode 229 - Majority Element II (All elements appearing > floor(n/3) times).
     * Time: O(n), Space: O(1).
     */
    public static List<Integer> majorityElementII(int[] nums) {
        int cand1 = 0, cand2 = 0, count1 = 0, count2 = 0;
        for (int num : nums) {
            if (count1 > 0 && num == cand1) {
                count1++;
            } else if (count2 > 0 && num == cand2) {
                count2++;
            } else if (count1 == 0) {
                cand1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                cand2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }
        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (num == cand1) count1++;
            else if (num == cand2) count2++;
        }
        List<Integer> res = new ArrayList<>();
        int threshold = nums.length / 3;
        if (count1 > threshold) res.add(cand1);
        if (count2 > threshold) res.add(cand2);
        return res;
    }

    /**
     * LeetCode 31 - Next Permutation in-place.
     * Time: O(n), Space: O(1).
     */
    public static void nextPermutation(int[] nums) {
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        if (i >= 0) {
            int j = nums.length - 1;
            while (nums[j] <= nums[i]) {
                j--;
            }
            swap(nums, i, j);
        }
        reverse(nums, i + 1, nums.length - 1);
    }

    private static void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
