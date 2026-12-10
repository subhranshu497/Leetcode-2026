package com.com.leetcode.dec;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReplaceElementsinanArray {
    public static void main(String[] args) {
        int [] nums = {1,2};
        int [][] operations = {{1,3},{2,1},{3,2}};
        int [] res = arrayChange(nums,operations);
        for(int r:res)
            System.out.print(r+", ");
    }

    private static int[] arrayChange(int[] nums, int[][] operations) {

        int [] res = Arrays.copyOf(nums, nums.length);
        //declare a map and put nums and index to map
        Map<Integer,Integer> map = IntStream.range(0,nums.length)
                .boxed()
                .collect(Collectors.toMap(i->nums[i],i->i));

        for(int [] operation:operations){
            int existing = operation[0];
            int newVal = operation[1];
            if(map.containsKey(existing)){
                int idx =map.get(existing);
                res[idx] = newVal;
                map.put(newVal, idx);
            }
        }
        return res;
    }
}
