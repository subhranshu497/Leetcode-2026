package com.com.leetcode.dec;


import java.util.Stack;

public class ConstructBinaryTreefromString {
    public static void main(String[] args) {
        String s = "4(2(3)(1))(6(5))";
        TreeNode2 treeNode1 = str2tree(s);
    }

    private static TreeNode2 str2tree(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }

        Stack<TreeNode2> stack = new Stack<>();
        TreeNode2 root = null;
        int n = s.length();
        int i = 0;

        while (i < n) {
            char ch = s.charAt(i);

            if (ch == '-' || Character.isDigit(ch)) {
                int st = i;
                if (s.charAt(i) == '-') {
                    i++;
                }
                while (i < n && Character.isDigit(s.charAt(i))) {
                    i++;
                }
                int val = Integer.parseInt(s.substring(st, i));
                TreeNode2 node = new TreeNode2(val);

                if (root == null) {
                    root = node;
                } else if (!stack.isEmpty()) {
                    TreeNode2 parent = stack.peek();
                    if (parent.left == null) {
                        parent.left = node;
                    } else {
                        parent.right = node;
                    }
                }

                stack.push(node);
            } else if (ch == ')') {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
                i++;
            } else {
                // '('
                i++;
            }
        }

        return root;
    }
}
class TreeNode2{
    int val;
    TreeNode2 left;
    TreeNode2 right;
    public TreeNode2(){}
    public TreeNode2(int val){
        this.val = val;
    }
    public TreeNode2(TreeNode2 left, TreeNode2 right){
        this.left = left;
        this.right = right;
    }
}
