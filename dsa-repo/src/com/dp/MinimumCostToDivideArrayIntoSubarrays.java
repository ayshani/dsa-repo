package com.dp;

import java.util.Arrays;

/*
3500. Minimum Cost to Divide Array Into Subarrays


You are given two integer arrays, nums and cost, of the same size, and an integer k.

You can divide nums into subarrays. The cost of the ith subarray consisting of elements nums[l..r] is:

(nums[0] + nums[1] + ... + nums[r] + k * i) * (cost[l] + cost[l + 1] + ... + cost[r]).
Note that i represents the order of the subarray: 1 for the first subarray, 2 for the second, and so on.

Return the minimum total cost possible from any valid division.



Example 1:

Input: nums = [3,1,4], cost = [4,6,6], k = 1

Output: 110

Explanation:

The minimum total cost possible can be achieved by dividing nums into subarrays [3, 1] and [4].
The cost of the first subarray [3,1] is (3 + 1 + 1 * 1) * (4 + 6) = 50.
The cost of the second subarray [4] is (3 + 1 + 4 + 1 * 2) * 6 = 60.

TC : o(n^2)
SC: o(n)
 */
public class MinimumCostToDivideArrayIntoSubarrays {

    public static void main(String[] args) {
        System.out.println(new MinimumCostToDivideArrayIntoSubarrays().minimumCost(
                new int[]{3,1,4}, new int[]{4,6,6}, 1
        ));
    }
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] s = new long[n + 1];
        long[] c = new long[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] f = new long[n + 1];
        Arrays.fill(f, Long.MAX_VALUE);
        f[0] = 0;
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < i; ++j) {
                long val =
                        f[j] + s[i] * (c[i] - c[j]) + (long) k * (c[n] - c[j]);
                f[i] = Math.min(f[i], val);
            }
        }
        return f[n];
    }
}
