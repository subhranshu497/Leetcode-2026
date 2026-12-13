package com.com.leetcode.dec;

public class ReplaceAllDigitswithCharacters {
    public static void main(String[] args) {
        String s = "a1b2c3d4e";
        String res = replaceDigits(s);
        System.out.println(res);
    }

    private static String replaceDigits(String s) {
        int len = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<len && i+1 <len;i+=2){
            char ch = s.charAt(i);
            int digit = (s.charAt(i+1)-'0')%26;
            char newChar = (char)(ch+digit);
            sb.append(ch);
            sb.append(newChar);
        }
        return sb.toString().length() != len?sb.append(s.charAt(len-1)).toString():sb.toString();
    }
}
