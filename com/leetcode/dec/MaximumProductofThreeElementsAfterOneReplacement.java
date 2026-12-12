package com.com.leetcode.dec;

public class MaximumProductofThreeElementsAfterOneReplacement {
    public static void main(String[] args) {
        int [] nums = {-5,7,0};
        long res = maxProductIII(nums);
        System.out.println(res);
    }

    private static long maxProductIII(int[] nums) {
        //case 1 - all positive num - then find the min and replace it with 10^5
        //case 2 - all negative num - then find the min and replace it with -10^5
        //case 3 - odd nums of negative num - find the min and replace it with 10^5
        //case 4 - even nums of
        int maxEl = Integer.MIN_VALUE;
        int secondMaxEl = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int abs = Math.abs(nums[i]);
            if (abs > maxEl) {
                secondMaxEl = maxEl;
                maxEl = abs;
            } else if (abs > secondMaxEl) {
                secondMaxEl = abs;
            }
        }

        return 1L * maxEl * secondMaxEl * 100000L;
    }
}
