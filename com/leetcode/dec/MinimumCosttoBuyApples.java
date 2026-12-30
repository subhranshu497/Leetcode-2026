package com.com.leetcode.dec;

import java.util.*;

public class MinimumCosttoBuyApples {
    public static void main(String[] args) {
        int [][] roads = {{1,2,4},{2,3,2},{2,4,5},{3,4,1},{1,3,4}};
        int [] appleCost = {56,42,102,301};
        int k =2;
        int n = 4;
        long [] res = minCostIII(n,roads,appleCost,k);
        for(long l:res)
            System.out.print(l+", ");
    }

    private static long[] minCostIII(int n, int[][] roads, int[] appleCost, int k) {
        //Step 1 - build the adj list
        Map<Integer, List<int[]>> map = new HashMap<>();
        for(int[] road:roads){
            int u = road[0]-1;
            int v = road[1]-1;
            int wt = road[2];
            map.computeIfAbsent(u, labmda -> new ArrayList<>()).add(new int[]{v,wt});
            map.computeIfAbsent(v, labmda -> new ArrayList<>()).add(new int[]{u,wt});
        }
        //to start Dijkstra
        long [] weight = new long[n];
        Arrays.fill(weight, Integer.MAX_VALUE);
        //first start the dijkstra from node 1
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a->a[1]));
        // 1-based appleCost array
        for (int i = 0; i < n; i++) {
            weight[i] = appleCost[i];
            pq.add(new long[]{i, weight[i]});
        }
        long factor = k + 1L;
        while(!pq.isEmpty()){
            long [] current = pq.poll();
            int u = (int) current[0];
            long wt_ = current[1];
            if(wt_ > weight[u]) continue; // already has the smallest value
            for(int[] nei:map.getOrDefault(u,new ArrayList<>())){
                int v = nei[0];
                long newWt = wt_+ factor*nei[1];
                if(newWt < weight[v]){
                    weight[v] = newWt;
                    pq.add(new long[]{v,newWt});
                }
            }
        }
        return weight;
    }
}
