package com.com.leetcode.dec;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FindCenterofStarGraph {
    public static void main(String[] args) {
        int [][] edges = {{1,2},{2,3},{4,2}};
        int res = findCenter(edges);
        System.out.println(res);
    }

    private static int findCenter(int[][] edges) {
        Map<Integer, List<Integer>> map= new HashMap<>();
        for(int [] edge:edges){
            map.computeIfAbsent(edge[0], k->new ArrayList<>()).add(edge[1]);
            map.computeIfAbsent(edge[1], k->new ArrayList<>()).add(edge[0]);
        }
        int n = map.size();
        for(Map.Entry<Integer,List<Integer>> e:map.entrySet()){
            List<Integer> val = e.getValue();
            if(val.size()==n-1)return e.getKey();
        }

        return 0;
    }
}
