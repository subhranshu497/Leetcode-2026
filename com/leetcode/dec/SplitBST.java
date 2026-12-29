package com.com.leetcode.dec;

import javax.swing.tree.TreeCellRenderer;

public class SplitBST {
    public static void main(String[] args) {
        TreeNode1 root = new TreeNode1(4);
        root.left = new TreeNode1(2);
        root.right = new TreeNode1(6);
        int target = 2;
        TreeNode1 [] res = splitBST(root, target);
    }

    private static TreeNode1[] splitBST(TreeNode1 root, int target) {
        if(root==null) return new TreeNode1[]{null,null};
        TreeNode1 [] splitted;
        if(target< root.val){
            splitted = splitBST(root.left, target);
            root.left = splitted[1];
            splitted[1]= root;
        }else {
            splitted = splitBST(root.right, target);
            root.right = splitted[0];
            splitted[0] = root;
        }
        return splitted;
    }

}

class TreeNode1{
    int val;
    TreeNode1 left;
    TreeNode1 right;
    TreeNode1(){}
    TreeNode1(int val){
        this.val = val;
    }
    TreeNode1(TreeNode1 left, TreeNode1 right){
        this.left = left;
        this.right = right;
    }
}
