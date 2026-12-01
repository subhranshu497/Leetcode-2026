package com.com.leetcode.dec;

public class UglyNumberIII {
    public static void main(String[] args) {
        int n =5, a=2, b=11, c=13;
        int res = nthUglyNumber(n,a,b,c);
        System.out.println(res);
    }

    private static int nthUglyNumber(int n, int a, int b, int c) {
        long l =1;
        long r = Long.MAX_VALUE;
        long lcmab = lcm(a,b);
        long lcmbc = lcm(b,c);
        long lcmac = lcm(a,c);
        long lcmabc = lcm(lcmab,c);
        while(l<r){
            long mid = l+(r-l)/2;
            long count =(mid/a + mid/b + mid/c)-(mid/lcmab + mid/lcmbc + mid/lcmac)+mid/lcmabc;
            if(count < n) l=mid+1;
            else r =mid;
        }
        return (int)l;
    }

    private static long lcm(long a, long b) {
        return (a*b)/gcdII(a,b);
    }

    private static long gcdII(long a, long b) {
        //base case
        if(b==0)return a;
        return gcdII(b, a%b);
    }
}
