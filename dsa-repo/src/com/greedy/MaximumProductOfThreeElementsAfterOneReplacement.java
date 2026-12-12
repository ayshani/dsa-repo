package com.greedy;
/*
3732. Maximum Product of Three Elements After One Replacement

You are given an integer array nums.

You must replace exactly one element in the array with any integer value in the range [-105, 105] (inclusive).

After performing this single replacement, determine the maximum possible product of any three elements at distinct indices from the modified array.

Return an integer denoting the maximum product achievable.



Example 1:

Input: nums = [-5,7,0]

Output: 3500000

Explanation:

Replacing 0 with -105 gives the array [-5, 7, -105], which has a product (-5) * 7 * (-105) = 3500000. The maximum product is 3500000.

TC : o(n)
SC: o(1)
 */
public class MaximumProductOfThreeElementsAfterOneReplacement {

    public static void main(String[] args) {
        System.out.println(new MaximumProductOfThreeElementsAfterOneReplacement().maxProduct(new int[]{-5, 7,0}));
    }
    public long maxProduct(int[] nums) {
        long mx = 0;
        long mx2 = 0;
        for (int x : nums) {
            long v = Math.abs((long) x);
            if (v > mx) {
                mx2 = mx;
                mx = v;
            } else if (v > mx2) {
                mx2 = v;
            }
        }
        return mx * mx2 * 100000L;
    }
}
