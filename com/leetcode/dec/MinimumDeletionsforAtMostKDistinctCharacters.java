package com.com.leetcode.dec;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MinimumDeletionsforAtMostKDistinctCharacters {
    public static void main(String[] args) {
        String s = "fgcww";
        int k = 2;
        int min = minDeletion(s,k);
        System.out.println(min);
    }

    private static int minDeletion(String s, int k) {
        int [] counts = new int[26];
        for(char ch:s.toCharArray()){
            counts[ch-'a']++;
        }
        Arrays.sort(counts);
        return Arrays.stream(counts,0,26-k).sum();
    }
}
