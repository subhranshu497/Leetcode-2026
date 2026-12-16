package com.com.leetcode.dec;

import java.util.Arrays;

public class LongestNonDecreasingSubarrayAfterReplacingatMostOneElement {
    public static void main(String[] args) {
        int [] nums = {1,2,3,1,2};
        int res = longestSubarrayI(nums);
        System.out.println(res);
    }

    private static int longestSubarrayI(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i]: length of longest non-decreasing subarray ending at index i
        int[] left = new int[n];
        Arrays.fill(left, 1);
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                left[i] = left[i - 1] + 1;
            }
            ans = Math.max(ans, left[i]);
        }

        // right[i]: length of longest non-decreasing subarray starting at index i
        int[] right = new int[n];
        Arrays.fill(right, 1);
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Consider replacing nums[i] (or extending without bridging)
        for (int i = 0; i < n; i++) {
            // Replace nums[i] with a value >= nums[i - 1] to extend left run by 1
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // Replace nums[i] with a value <= nums[i + 1] to start right run 1 earlier
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // Bridge left[i - 1] and right[i + 1] by setting nums[i] in [nums[i-1], nums[i+1]]
            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
            }
        }

        return ans;
    }
}
