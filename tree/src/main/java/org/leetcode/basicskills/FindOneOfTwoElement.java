package org.leetcode.basicskills;

import org.leetcode.dto.TreeNode;

public class FindOneOfTwoElement {

    public TreeNode findOneOfTwoElement(TreeNode root, int val1, int val2) {
        if  (root == null) {
            return null;
        }
        if (root.val == val1 || root.val == val2) {
            return root;
        }
        TreeNode left = findOneOfTwoElement(root.leftNode, val1, val2);
        TreeNode right = findOneOfTwoElement(root.rightNode, val1, val2);
        return  left != null ? left :right;
    }
    public static void main(String[] args) {

    }
}
