package com.com.leetcode.dec;

public class MinimumAverageDifference {
    public static void main(String[] args) {
        int [] nums = {2,5,3,9,5,3};
        int res = minimumAverageDifference(nums);
        System.out.println(res);
    }

    private static int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        //step 1 - calcuate prefix sum from left to right
        long [] ltoR = new long[n];
        ltoR[0] = nums[0];
        for(int i=1;i<n;i++){
            ltoR[i] = ltoR[i-1]+nums[i];
        }
        //step 2 - calculate prefix sum from right to left
        long [] rtoL = new long[n];
        rtoL[n-1] = nums[n-1];
        for(int i=n-2;i>=0;i--){
            rtoL[i] = rtoL[i+1]+nums[i];
        }
        int i = 0;
        long res = Long.MAX_VALUE;
        int minIdx =-1;
        while (i<n){
            int div = n-i-1==0?1:n-i-1;
           long temp= Math.abs((ltoR[i]/(i+1))-((rtoL[i]-nums[i])/div));
            if(temp<res){
                res = temp;
                minIdx = i;
            }
            i++;
        }
        return minIdx;
    }
}
