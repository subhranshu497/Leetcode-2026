package com.com.leetcode.dec;

import java.util.*;

public class SmallestStringWithSwaps {
    public static void main(String[] args) {
        String s = "dcab";
        List<List<Integer>> pairs = new ArrayList<>();
        pairs.add(Arrays.asList(0, 3));
        pairs.add(Arrays.asList(1, 2));
        String str = smallestStringWithSwaps(s, pairs);
        System.out.println(str);
    }

    private static String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        char[] result = new char[n];
        Map<Integer, List<Integer>> components = groupComponents(n , pairs);
        for (List<Integer> indices : components.values()) {
            // 1. Sort indices ascending so characters land in left-to-right slots
            Collections.sort(indices);

            // 2. Collect characters at those indices and sort ascending
            List<Character> chars = new ArrayList<>(indices.size());
            for (int idx : indices) {
                chars.add(s.charAt(idx));
            }
            Collections.sort(chars);

            // 3. Place smallest character at smallest index, and so on
            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }
    private static Map<Integer, List<Integer>> groupComponents(int n , List<List<Integer>> pairs){
        int [] parent = new int[n];
        for(int i=0;i<n;i++){
            parent[i] =i;
        }
        for(List<Integer> pair:pairs){
            unionI(parent, pair.get(0), pair.get(1));
        }
        Map<Integer, List<Integer>> components = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = findII(parent, i);
            components.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }
        return components;
    }

    private static void unionI(int[] parent, int a, int b) {
        int parentA = findII(parent,a);
        int parentB = findII(parent,b);
        if(parentA != parentB)
            parent[parentB] = parentA;
    }

    private static int findII(int[] parent, int x) {
        while (parent[x] !=x){
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
