package com.com.leetcode.dec;

import java.util.ArrayList;
import java.util.List;

public class SumofSubarrayRanges {
    public static void main(String[] args) {
        int [] nums = {1,2,3};
        long res = subArrayRanges(nums);
        System.out.println(res);
    }

    private static long subArrayRanges(int[] nums) {
        int n = nums.length;
        long res = 0;
        for(int i=0;i<n;i++){
            int maxEl = nums[i];
            int minEl = nums[i];
            for(int j=i;j<n;j++){
                maxEl = Math.max(maxEl, nums[j]);
                minEl = Math.min(minEl,nums[j]);
                long diff = maxEl-minEl;
                res +=diff;
            }
        }
        return res;
    }
}
