package com.ramana.dsa.problems;

/**
 * Bit Manipulation and Mathematical DSA problems.
 */
public final class BitManipulationAndMathProblems {

    private BitManipulationAndMathProblems() {
    }

    /**
     * LeetCode 136 - Single Number (every element appears twice except one).
     * Time: O(n), Space: O(1).
     */
    public static int singleNumber(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }
        return xor;
    }

    /**
     * LeetCode 137 - Single Number II (every element appears three times except one).
     * Time: O(n), Space: O(1).
     */
    public static int singleNumberII(int[] nums) {
        int ones = 0;
        int twos = 0;
        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }
        return ones;
    }

    /**
     * LeetCode 260 - Single Number III (two elements appear once, others twice).
     * Time: O(n), Space: O(1).
     */
    public static int[] singleNumberIII(int[] nums) {
        int xorAll = 0;
        for (int num : nums) {
            xorAll ^= num;
        }
        int lowestSetBit = xorAll & -xorAll;
        int a = 0, b = 0;
        for (int num : nums) {
            if ((num & lowestSetBit) != 0) a ^= num;
            else b ^= num;
        }
        return new int[]{a, b};
    }

    /**
     * LeetCode 191 - Number of 1 Bits (Brian Kernighan's bit-clearing loop).
     * Time: O(set bits), Space: O(1).
     */
    public static int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }

    /**
     * LeetCode 190 - Reverse Bits of a 32-bit unsigned integer.
     * Time: O(1), Space: O(1).
     */
    public static int reverseBits(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            res = (res << 1) | (n & 1);
            n >>>= 1;
        }
        return res;
    }

    /**
     * LeetCode 268 - Missing Number in [0..n].
     * Time: O(n), Space: O(1).
     */
    public static int missingNumber(int[] nums) {
        int xor = nums.length;
        for (int i = 0; i < nums.length; i++) {
            xor ^= i ^ nums[i];
        }
        return xor;
    }

    /**
     * LeetCode 231 - Power of Two.
     * Time: O(1), Space: O(1).
     */
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    /**
     * LeetCode 204 - Count Primes strictly less than n (Sieve of Eratosthenes).
     * Time: O(n log log n), Space: O(n).
     */
    public static int countPrimes(int n) {
        if (n <= 2) return 0;
        boolean[] composite = new boolean[n];
        int count = n / 2; // odd candidates; 2 counts as 1, 1 excluded
        for (int i = 3; (long) i * i < n; i += 2) {
            if (!composite[i]) {
                for (int j = i * i; j < n; j += 2 * i) {
                    if (!composite[j]) {
                        composite[j] = true;
                        count--;
                    }
                }
            }
        }
        return count;
    }

    /**
     * LeetCode 50 - Pow(x, n) via Binary Exponentiation.
     * Time: O(log |n|), Space: O(1).
     */
    public static double myPow(double x, int n) {
        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }
        double result = 1.0;
        double base = x;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result *= base;
            }
            base *= base;
            exp >>= 1;
        }
        return result;
    }

    /**
     * LeetCode 371 - Sum of Two Integers without '+' or '-'.
     * Time: O(1) (up to 32 iterations), Space: O(1).
     */
    public static int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a ^= b;
            b = carry;
        }
        return a;
    }

    /**
     * LeetCode 2220 - Minimum Bit Flips to Convert Number.
     * Time: O(1), Space: O(1).
     */
    public static int minBitFlips(int start, int goal) {
        return Integer.bitCount(start ^ goal);
    }

    /**
     * LeetCode 2433 - Find The Original Array of Prefix Xor.
     * Time: O(n), Space: O(n).
     */
    public static int[] findPrefixXorOriginal(int[] pref) {
        int[] arr = new int[pref.length];
        arr[0] = pref[0];
        for (int i = 1; i < pref.length; i++) {
            arr[i] = pref[i] ^ pref[i - 1];
        }
        return arr;
    }
}
