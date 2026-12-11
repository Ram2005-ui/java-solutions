package com.ramana.dsa.problems;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Binary Search (index & answer-space) and Stack / Monotonic Stack problems.
 */
public final class BinarySearchAndStackProblems {

    private BinarySearchAndStackProblems() {
    }

    /**
     * LeetCode 33 - Search in Rotated Sorted Array.
     * Time: O(log n), Space: O(1).
     */
    public static int searchRotatedSorted(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    /**
     * LeetCode 875 - Koko Eating Bananas (Binary Search on monotonic answer space).
     * Time: O(n log maxPile), Space: O(1).
     */
    public static int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (canFinish(piles, h, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private static boolean canFinish(int[] piles, int hoursLimit, int speed) {
        long hours = 0;
        for (int pile : piles) {
            hours += (pile + speed - 1L) / speed;
        }
        return hours <= hoursLimit;
    }

    /**
     * LeetCode 20 - Valid Parentheses.
     * Time: O(n), Space: O(n).
     */
    public static boolean isValidParentheses(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            switch (ch) {
                case '(' -> stack.push(')');
                case '[' -> stack.push(']');
                case '{' -> stack.push('}');
                default -> {
                    if (stack.isEmpty() || stack.pop() != ch) {
                        return false;
                    }
                }
            }
        }
        return stack.isEmpty();
    }

    /**
     * LeetCode 739 - Daily Temperatures (Monotonic Decreasing Stack).
     * Time: O(n), Space: O(n).
     */
    public static int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevDay = stack.pop();
                answer[prevDay] = i - prevDay;
            }
            stack.push(i);
        }
        return answer;
    }

    /**
     * LeetCode 84 - Largest Rectangle in Histogram (Monotonic Increasing Stack).
     * Time: O(n), Space: O(n).
     */
    public static int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;

        for (int i = 0; i <= n; i++) {
            int currentHeight = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
    }

    /**
     * LeetCode 150 - Evaluate Reverse Polish Notation.
     * Time: O(n), Space: O(n).
     */
    public static int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : tokens) {
            switch (token) {
                case "+" -> stack.push(stack.pop() + stack.pop());
                case "-" -> {
                    int b = stack.pop();
                    int a = stack.pop();
                    stack.push(a - b);
                }
                case "*" -> stack.push(stack.pop() * stack.pop());
                case "/" -> {
                    int b = stack.pop();
                    int a = stack.pop();
                    stack.push(a / b);
                }
                default -> stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }

    /**
     * LeetCode 155 - Min Stack supporting O(1) push, pop, top, and getMin.
     */
    public static final class MinStack {
        private final Deque<Integer> values = new ArrayDeque<>();
        private final Deque<Integer> mins = new ArrayDeque<>();

        public void push(int val) {
            values.push(val);
            if (mins.isEmpty() || val <= mins.peek()) {
                mins.push(val);
            }
        }

        public void pop() {
            int removed = values.pop();
            if (removed == mins.peek()) {
                mins.pop();
            }
        }

        public int top() {
            return values.peek();
        }

        public int getMin() {
            return mins.peek();
        }
    }

    /**
     * LeetCode 704 - Classic Binary Search.
     * Time: O(log n), Space: O(1).
     */
    public static int binarySearch(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    /**
     * LeetCode 34 - Find First and Last Position of Element in Sorted Array.
     * Time: O(log n), Space: O(1).
     */
    public static int[] searchRange(int[] nums, int target) {
        int first = findBound(nums, target, true);
        if (first == -1) return new int[]{-1, -1};
        int last = findBound(nums, target, false);
        return new int[]{first, last};
    }

    private static int findBound(int[] nums, int target, boolean isFirst) {
        int left = 0, right = nums.length - 1, ans = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                ans = mid;
                if (isFirst) right = mid - 1;
                else left = mid + 1;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    /**
     * LeetCode 74 - Search a 2D Matrix (globally sorted rows).
     * Time: O(log(R * C)), Space: O(1).
     */
    public static boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length, cols = matrix[0].length;
        int left = 0, right = rows * cols - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int val = matrix[mid / cols][mid % cols];
            if (val == target) return true;
            if (val < target) left = mid + 1;
            else right = mid - 1;
        }
        return false;
    }

    /**
     * LeetCode 240 - Search a 2D Matrix II (row & column sorted, staircase search).
     * Time: O(R + C), Space: O(1).
     */
    public static boolean searchMatrixStaircase(int[][] matrix, int target) {
        int r = 0, c = matrix[0].length - 1;
        while (r < matrix.length && c >= 0) {
            if (matrix[r][c] == target) return true;
            if (matrix[r][c] > target) c--;
            else r++;
        }
        return false;
    }

    /**
     * LeetCode 153 - Find Minimum in Rotated Sorted Array.
     * Time: O(log n), Space: O(1).
     */
    public static int findMinRotated(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) left = mid + 1;
            else right = mid;
        }
        return nums[left];
    }

    /**
     * LeetCode 4 - Median of Two Sorted Arrays (Binary partition on shorter array).
     * Time: O(log(min(m, n))), Space: O(1).
     */
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int m = nums1.length, n = nums2.length;
        int left = 0, right = m;
        int half = (m + n + 1) / 2;

        while (left <= right) {
            int i = left + (right - left) / 2;
            int j = half - i;
            int aLeft = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int aRight = (i == m) ? Integer.MAX_VALUE : nums1[i];
            int bLeft = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int bRight = (j == n) ? Integer.MAX_VALUE : nums2[j];

            if (aLeft <= bRight && bLeft <= aRight) {
                if (((m + n) & 1) == 1) {
                    return Math.max(aLeft, bLeft);
                }
                return (Math.max(aLeft, bLeft) + Math.min(aRight, bRight)) / 2.0;
            } else if (aLeft > bRight) {
                right = i - 1;
            } else {
                left = i + 1;
            }
        }
        throw new IllegalArgumentException("Input arrays are not sorted");
    }

    /**
     * LeetCode 410 - Split Array Largest Sum (Binary search on minimized max partition sum).
     * Time: O(n log(sum - max)), Space: O(1).
     */
    public static int splitArrayLargestSum(int[] nums, int k) {
        int left = 0, right = 0;
        for (int num : nums) {
            left = Math.max(left, num);
            right += num;
        }
        while (left < right) {
            int mid = left + (right - left) / 2;
            int subarrays = 1, currentSum = 0;
            for (int num : nums) {
                if (currentSum + num > mid) {
                    subarrays++;
                    currentSum = num;
                } else {
                    currentSum += num;
                }
            }
            if (subarrays <= k) right = mid;
            else left = mid + 1;
        }
        return left;
    }

    /**
     * LeetCode 1482 - Minimum Number of Days to Make m Bouquets.
     * Time: O(n log maxDay), Space: O(1).
     */
    public static int minDaysForBouquets(int[] bloomDay, int m, int k) {
        if ((long) m * k > bloomDay.length) return -1;
        int left = Integer.MAX_VALUE, right = 0;
        for (int d : bloomDay) {
            left = Math.min(left, d);
            right = Math.max(right, d);
        }
        while (left < right) {
            int mid = left + (right - left) / 2;
            int bouquets = 0, adjacent = 0;
            for (int d : bloomDay) {
                if (d <= mid) {
                    if (++adjacent == k) {
                        bouquets++;
                        adjacent = 0;
                    }
                } else {
                    adjacent = 0;
                }
            }
            if (bouquets >= m) right = mid;
            else left = mid + 1;
        }
        return left;
    }

    /**
     * LeetCode 1552 - Magnetic Force Between Two Balls.
     * Time: O(n log n + n log maxDist), Space: O(1).
     */
    public static int maxMagneticDistance(int[] position, int m) {
        int[] sorted = position.clone();
        java.util.Arrays.sort(sorted);
        int left = 1, right = sorted[sorted.length - 1] - sorted[0];
        int ans = 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int placed = 1, lastPos = sorted[0];
            for (int i = 1; i < sorted.length && placed < m; i++) {
                if (sorted[i] - lastPos >= mid) {
                    placed++;
                    lastPos = sorted[i];
                }
            }
            if (placed >= m) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    /**
     * LeetCode 85 - Maximal Rectangle in binary matrix (Histogram DP + Monotonic Stack).
     * Time: O(R * C), Space: O(C).
     */
    public static int maximalRectangle(char[][] matrix) {
        if (matrix == null || matrix.length == 0) return 0;
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int best = 0;
        for (char[] row : matrix) {
            for (int c = 0; c < cols; c++) {
                heights[c] = (row[c] == '1') ? heights[c] + 1 : 0;
            }
            best = Math.max(best, largestRectangleArea(heights));
        }
        return best;
    }

    /**
     * LeetCode 402 - Remove K Digits (Monotonic Increasing Stack).
     * Time: O(n), Space: O(n).
     */
    public static String removeKdigits(String num, int k) {
        StringBuilder stack = new StringBuilder();
        int remaining = k;
        for (int i = 0; i < num.length(); i++) {
            char ch = num.charAt(i);
            while (remaining > 0 && stack.length() > 0 && stack.charAt(stack.length() - 1) > ch) {
                stack.deleteCharAt(stack.length() - 1);
                remaining--;
            }
            if (stack.length() > 0 || ch != '0') {
                stack.append(ch);
            }
        }
        while (remaining > 0 && stack.length() > 0) {
            stack.deleteCharAt(stack.length() - 1);
            remaining--;
        }
        return stack.length() == 0 ? "0" : stack.toString();
    }

    /**
     * LeetCode 735 - Asteroid Collision.
     * Time: O(n), Space: O(n).
     */
    public static int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int ast : asteroids) {
            boolean alive = true;
            while (alive && ast < 0 && !stack.isEmpty() && stack.peek() > 0) {
                int top = stack.peek();
                if (top < -ast) {
                    stack.pop();
                } else if (top == -ast) {
                    stack.pop();
                    alive = false;
                } else {
                    alive = false;
                }
            }
            if (alive) stack.push(ast);
        }
        int[] res = new int[stack.size()];
        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = stack.pop();
        }
        return res;
    }

    /**
     * LeetCode 503 - Next Greater Element II (Circular Array Monotonic Stack).
     * Time: O(n), Space: O(n).
     */
    public static int[] nextGreaterElementsCircular(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        java.util.Arrays.fill(ans, -1);
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < 2 * n; i++) {
            int num = nums[i % n];
            while (!stack.isEmpty() && nums[stack.peek()] < num) {
                ans[stack.pop()] = num;
            }
            if (i < n) stack.push(i);
        }
        return ans;
    }

    /**
     * LeetCode 394 - Decode String (e.g. "3[a2[c]]" -> "accaccacc").
     * Time: O(output length), Space: O(n).
     */
    public static String decodeString(String s) {
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> textStack = new ArrayDeque<>();
        StringBuilder current = new StringBuilder();
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                count = count * 10 + (ch - '0');
            } else if (ch == '[') {
                countStack.push(count);
                textStack.push(current);
                current = new StringBuilder();
                count = 0;
            } else if (ch == ']') {
                int repeat = countStack.pop();
                StringBuilder decoded = textStack.pop();
                decoded.append(String.valueOf(current).repeat(repeat));
                current = decoded;
            } else {
                current.append(ch);
            }
        }
        return current.toString();
    }
}
