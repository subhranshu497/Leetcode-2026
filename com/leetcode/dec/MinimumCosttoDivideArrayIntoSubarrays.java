package com.com.leetcode.dec;

import java.util.Deque;
import java.util.LinkedList;

public class MinimumCosttoDivideArrayIntoSubarrays {
    public static void main(String[] args) {
        int [] nums = {3,1,4};
        int [] cost = {4,6,6};
        int k =1;
        long res = minimumCostIIIII(nums,cost,k);
        System.out.println(res);
    }

    /**
     * You are given two integer arrays, nums and cost, of the same size, and an integer k.
     *
     * You can divide nums into subarrays. The cost of the ith subarray consisting of elements nums[l..r] is:
     *
     * (nums[0] + nums[1] + ... + nums[r] + k * i) * (cost[l] + cost[l + 1] + ... + cost[r]).
     * Note that i represents the order of the subarray: 1 for the first subarray, 2 for the second, and so on.
     *
     * Return the minimum total cost possible from any valid division.
     * @param nums
     * @param cost
     * @param k
     * @return
     */
    private static long minimumCostIIIII(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long res = Long.MAX_VALUE;

        // Build prefix sum arrays
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // dp[i][j] = minimum cost to divide nums[0..i-1] into exactly j subarrays
        long[][] dp = new long[n + 1][n + 1];

        // Initialize with infinity
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                dp[i][j] = Long.MAX_VALUE;
            }
        }

        // Base case: 0 elements with 0 subarrays costs 0
        dp[0][0] = 0;

        // Optimized DP using 1D array iteration
        long[] prev = new long[n + 1];
        for (int i = 0; i <= n; i++) {
            prev[i] = dp[i][0];
        }

        for (int j = 1; j <= n; j++) {
            long[] curr = new long[n + 1];
            for (int i = 0; i <= n; i++) {
                curr[i] = Long.MAX_VALUE;
            }

            for (int i = j; i <= n; i++) {
                for (int p = j - 1; p < i; p++) {
                    if (prev[p] != Long.MAX_VALUE) {
                        long costOfSubarray = (prefixNums[i] + (long) k * j) * (prefixCost[i] - prefixCost[p]);
                        curr[i] = Math.min(curr[i], prev[p] + costOfSubarray);
                    }
                }
            }

            long currRes = curr[n];
            if (currRes == Long.MAX_VALUE) break; // Can't form j subarrays
            res = Math.min(res, currRes);

            // Early termination: if cost increased significantly, no point continuing
            if (j > 1 && currRes > res * 2) break;

            prev = curr;
        }

        return res;
    }
}
