package com.com.leetcode.dec;

import java.util.*;

public class ValidArrangementofPairs {
    public static void main(String[] args) {
        int[][] pairs = {{5,1},{4,5},{11,9},{9,4}};
        int [][] res = validArrangement(pairs);
        for(int [] r:res){
            for(int num:r){
                System.out.print(num+", ");
            }
            System.out.println();
        }
    }

    private static int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        Map<Integer, List<Integer>> map = new HashMap<>();
        Map<Integer,Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        for(int [] pair:pairs){
            map.computeIfAbsent(pair[0], k->new ArrayList<>()).add(pair[1]);
            inDegree.put(pair[1],inDegree.getOrDefault(pair[1],0)+1);
            outDegree.put(pair[0],outDegree.getOrDefault(pair[0],0)+1);
        }
        int st = pairs[0][0];
        //find start node using Euler's path
        for(int node:map.keySet()){
            int in = inDegree.getOrDefault(node,0);
            int out = outDegree.getOrDefault(node,0);
            if(out-in==1){
                st = node;
                break;
            }
        }
        //dfs
        List<Integer> eulerPath = new ArrayList<>();
        dfsEulerPath(st, map, eulerPath);
        //collect the result
        Collections.reverse(eulerPath);
        int [][] res = new int[eulerPath.size()-1][2];
        for(int i=0;i< eulerPath.size()-1;i++){
            res[i][0] = eulerPath.get(i);
            res[i][1] = eulerPath.get(i+1);
        }
        return res;
    }

    private static void dfsEulerPath(int curr, Map<Integer, List<Integer>> map, List<Integer> eulerPath) {
        List<Integer> neighbors = map.get(curr);
        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.remove(neighbors.size() - 1);
            dfsEulerPath(next, map, eulerPath);
        }
        eulerPath.add(curr);
    }
}
