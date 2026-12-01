package com.binarysearch;
/*
1201. Ugly Number III

An ugly number is a positive integer that is divisible by a, b, or c.

Given four integers n, a, b, and c, return the nth ugly number.



Example 1:

Input: n = 3, a = 2, b = 3, c = 5
Output: 4
Explanation: The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3rd is 4.

TC : O(logV+logC)
SC: o(1

 */
public class UglyNumberIII {

    public static void main(String[] args) {
        System.out.println(new UglyNumberIII().nthUglyNumber(3,2,3,5));
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        // Precompute four LCMs so each evaluation of f(x) takes O(1) time.
        long lab = lcm(a, b);
        long lac = lcm(a, c);
        long lbc = lcm(b, c);
        long labc = lcm(lab, c);

        // Binary search for the smallest x with f(x) >= n, the n-th ugly number.
        long lo = 1,
                hi = 2000000000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (countUgly(mid, a, b, c, lab, lac, lbc, labc) >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    // Inclusion-exclusion: count the ugly numbers in [1, x].
    private long countUgly(
            long x,
            long a,
            long b,
            long c,
            long lab,
            long lac,
            long lbc,
            long labc
    ) {
        return x / a + x / b + x / c - x / lab - x / lac - x / lbc + x / labc;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
}
