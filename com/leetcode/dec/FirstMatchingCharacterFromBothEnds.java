package com.com.leetcode.dec;

public class FirstMatchingCharacterFromBothEnds {
    public static void main(String[] args) {
        String s = "abc";
        int res = firstMatchingIndex(s);
        System.out.println(res);
    }
    public static int firstMatchingIndex(String s) {
        int n = s.length();
        int i=0, j=n-1;
        while(i<=j){
            if(s.charAt(i)==s.charAt(j))
            {
                return i;
            }
            i++;
            j--;
        }
        return -1;
    }
}
