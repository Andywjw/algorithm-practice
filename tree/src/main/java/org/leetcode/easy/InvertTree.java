package org.leetcode.easy;

import org.leetcode.dto.Instance;
import org.leetcode.dto.TreeNode;

public class InvertTree {

    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return  null;
        }
        TreeNode left = invertTree(root.left);
        TreeNode right = invertTree(root.right);
        root.left = right;
        root.right = left;
        return root;
    }

    public static void main(String[] args) {
        InvertTree invertTree = new InvertTree();
        TreeNode treeNode = invertTree.invertTree(Instance.getInstanceTreeNode());
        System.out.println();
    }
}
