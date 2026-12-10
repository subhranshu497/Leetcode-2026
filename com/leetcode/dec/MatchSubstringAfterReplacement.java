package com.com.leetcode.dec;

import java.util.*;

public class MatchSubstringAfterReplacement {
    public static void main(String[] args) {
        String s = "fool3e7bar";
        String sub = "leet";
        char [][] mappings ={{'e','3'},{'t','7'},{'t','8'}};
        boolean flag = matchReplacement(s,sub,mappings);
        System.out.println(flag);
    }

    private static boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();

        Map<Character, Set<Character>> mp = new HashMap<>();
        for (char[] mapping : mappings) {
            char from = mapping[0];
            char to = mapping[1];

            mp.computeIfAbsent(from, k -> new HashSet<>()).add(to);
        }

        for (int i = 0; i <= m - n; i++) {
            boolean found = true;

            for (int j = 0; j < n; j++) {
                char c1 = sub.charAt(j);
                char c2 = s.charAt(i + j);

                if (c1 != c2 && !mp.getOrDefault(c1, Collections.emptySet()).contains(c2)) {
                    found = false;
                    break;
                }
            }

            if (found)
                return true;
        }

        return false;
    }
}
