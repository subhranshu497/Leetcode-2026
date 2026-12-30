package com.com.leetcode.dec;

import java.util.HashMap;
import java.util.Map;

public class KthDistinctStringinanArray {
    public static void main(String[] args) {
        String [] arr = {"b","a","c","a"};
        int k =2;
        String res = kthDistinct(arr, k);
        System.out.println(res);
    }

    private static String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        for(String s:arr)
            map.put(s, map.getOrDefault(s, 0)+1);
        String res ="";
        for(String s:arr){
            if(map.get(s)==1){
                k -=1;
            }
            if(k==0){
                res = s;
                break;
            }
        }
        return res;
    }
}
