package org.leetcode.higher;

import org.leetcode.dto.Instance;
import org.leetcode.dto.TreeNode;
import com.alibaba.fastjson.JSONObject;


public class LCA {

    public void findNode(TreeNode root, int val) {
        TreeNode root1 = findRoot(root, val);
        System.out.println(root1.val);
    }

    public TreeNode findRoot(TreeNode root, int val) {
        if (root == null) {
            return null;
        }

        if (root.val == val) {
            return root;
        }
        if (root.leftNode != null) {
            findRoot(root.leftNode, val);
        }
        if (root.rightNode != null) {
            findRoot(root.rightNode, val);
        }
        return null;
    }

    TreeNode find(TreeNode root, int val) {
        // base case
        if (root == null) {
            return null;
        }
        // 看看 root.val 是不是要找的
        if (root.val == val) {
            return root;
        }
        // root 不是目标节点，那就去左子树找
        TreeNode left = find(root.leftNode, val);
        if (left != null) {
            return left;
        }
        // 左子树找不着，那就去右子树找
        TreeNode right = find(root.rightNode, val);
        if (right != null) {
            return right;
        }
        // 实在找不到了
        return null;
    }


    public static void main(String[] args) {
        LCA lca = new LCA();
        lca.find(Instance.getInstanceTreeNode(), 5);
    }
}
