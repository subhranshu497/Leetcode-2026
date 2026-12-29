package com.com.leetcode.dec;

import java.util.*;

//this is with tle , will be fixed in the future
public class MaximumProfitfromValidTopologicalOrderinDAG {

    private static int [] memo = new int[1<<22];
    public static void main(String[] args) {
        int n = 3;
        int [][] edges = {{0,1},{0,2}};
        int [] score = {1,6,3};
        int res = maxProfitIIII(n, edges, score);
        System.out.println(res);
    }

    private static int maxProfitIIII(int n, int[][] edges, int[] score) {
        Arrays.fill(memo, -1);
        //step 1 - create the adjacency list
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        int [] inDegree = new int[n];
        int [] outDegree = new int[n];
        for(int [] edge:edges){
            int u = edge[0];
            int v = edge[1];
            adjList.computeIfAbsent(u, k->new ArrayList<>()).add(v);
            inDegree[v]++;
            outDegree[u]++;
        }
        return solveMaxProfit(0,n,inDegree,adjList,score);
    }

    private static int solveMaxProfit(int mask, int n, int[] inDegree, Map<Integer, List<Integer>> adjList, int[] score) {
        //if all the bits are set
        if(mask == (1<<n)-1) return 0;
        if(memo[mask] !=-1) return memo[mask];
        int pos = Integer.bitCount(mask)+1;
        int best = 0;
        for(int i=0;i<n;i++){
            if((mask & (1<<i))!=0) continue; // already visited
            if(inDegree[i] !=0) continue; // parents are yet to be visited
            List<Integer> children = adjList.getOrDefault(i, new ArrayList<>());

            for(int child:children)
                inDegree[child]--;
            best = Math.max(best,score[i]*pos + solveMaxProfit(mask | (1<<i),n,inDegree,adjList,score));

            for (int child:children)
                inDegree[child]++;
        }
        return memo[mask]=best;
    }
}
