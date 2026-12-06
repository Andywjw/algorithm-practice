package org.leetcode.basicskills;

import org.leetcode.dto.Instance;
import org.leetcode.dto.TreeNode;

public class FindElement {

    private static TreeNode toFindNode;

    public TreeNode find(TreeNode root, int val) {
       if (root == null) {
           return null;
       }

       if (root.val == val) {
           return root;
       }

       TreeNode leftTreeNode = find(root.leftNode, val);
       if (leftTreeNode != null) {
           return leftTreeNode;
       }

        TreeNode rightTreeNode = find(root.rightNode, val);
        if (rightTreeNode != null) {
            return rightTreeNode;
        }

        return null;
    }

    public TreeNode find2(TreeNode root, int val) {
        if (root != null) {
            System.out.println(root.val);
        }
        if (root == null) {
            return null;
        }

        if (root.val == val) {
            return root;
        }

        TreeNode left = find2(root.leftNode, val);
        TreeNode right = find2(root.rightNode, val);
        return left != null ? left : right;
    }


    public static void main(String[] args) {
        TreeNode instanceNode = Instance.getInstanceTreeNode();
        FindElement findElement = new FindElement();
        TreeNode treeNode = findElement.find2(instanceNode, 3);
        System.out.printf(String.valueOf(treeNode.val));
    }
}
