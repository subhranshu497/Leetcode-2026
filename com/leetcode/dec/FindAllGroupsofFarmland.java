package com.com.leetcode.dec;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FindAllGroupsofFarmland {

    private static int [][] directions = {{0,1},{0,-1},{1,0},{-1,0}};
    public static void main(String[] args) {
        int [][] land = {{1,0,0},{0,1,1},{0,1,1}};
        int [][] res = findFarmland(land);
        for(int [] r:res)
            for(int rr:r)
                System.out.print(rr+" ");
    }

    private static int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        boolean [][] visited = new boolean[m][n];
        List<List<List<Integer>>> list = new ArrayList<>();


        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1 && !visited[i][j]){
                    List<List<Integer>> tempList = new ArrayList<>();
                    findLandDfs(land,m,n,i,j,visited,tempList);
                    list.add(tempList);
                }
            }
        }

        int [][] res = new int[list.size()][4];
        //form the res
        for(int i=0;i<list.size();i++){
            int minR = Integer.MAX_VALUE, minC = Integer.MAX_VALUE;
            int maxR = Integer.MIN_VALUE, maxC = Integer.MIN_VALUE;
            for (List<Integer> cell : list.get(i)) {
                int r = cell.get(0), c = cell.get(1);
                minR = Math.min(minR, r);
                minC = Math.min(minC, c);
                maxR = Math.max(maxR, r);
                maxC = Math.max(maxC, c);
            }
            res[i][0] = minR;
            res[i][1] = minC;
            res[i][2] = maxR;
            res[i][3] = maxC;
        }
        return res;
    }

    private static void findLandDfs(int[][] land, int m, int n, int i, int j, boolean[][] visited, List<List<Integer>> tempList) {
        //base case
        if(i<0 || i>=m || j<0 || j>=n || visited[i][j] || land[i][j]==0)return;

        visited[i][j] =true;
        List<Integer> l = List.of(i,j);
        tempList.add(l);

        for(int [] direction:directions){
            int i_ = i+direction[0];
            int j_ = j+direction[1];
            findLandDfs(land,m,n,i_,j_,visited,tempList);
        }
    }
}
