package com.com.leetcode.dec;

public class CountFertilePyramidsinaLand {
    public static void main(String[] args) {
        int [][] grid = {{0,1,1,0},{1,1,1,1}};
        int count = countPyramids(grid);
        System.out.println(count);
    }

    private static int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int res = countPyramidDp(m,n,grid);
        int [][] reversed = new int[m][n];
        for(int i=0;i<m;i++){
            reversed[i] = grid[m-1-i];
        }
        res +=countPyramidDp(m,n,reversed);
        return res;
    }

    private static int countPyramidDp(int m, int n, int[][] grid) {
        int [][] workingGrid = new int[m][];
        for(int i=0;i<m;i++){
            workingGrid[i]= grid[i].clone();
        }
        int res = 0;
        for(int i=1;i<m;i++){
            for(int j=1;j<n-1;j++){
                //can it be apex of inverted pyramid
                if(workingGrid[i][j]==1 && workingGrid[i-1][j]>=1){
                    workingGrid[i][j]= Math.min(workingGrid[i-1][j-1],workingGrid[i-1][j+1])+1;
                    res +=workingGrid[i][j]-1;
                }
            }
        }
        return res;
    }
}
