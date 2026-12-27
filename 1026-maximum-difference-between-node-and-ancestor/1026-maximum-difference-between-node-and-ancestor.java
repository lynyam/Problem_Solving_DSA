/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int maxAncestorDiff(TreeNode root) {
        if (root == null) return 0;
        return dfs(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int dfs(TreeNode root, int max, int min) {
        int curr = Integer.MIN_VALUE;
        if (max != Integer.MIN_VALUE && min != Integer.MAX_VALUE)
            curr = Math.max(Math.abs(root.val - max), Math.abs(root.val - min));
        max = Math.max(root.val, max);
        min = Math.min(root.val, min);
        int childMax = Integer.MIN_VALUE;
        if (root.left != null && root.right != null)
            childMax = Math.max(dfs(root.left, max, min), dfs(root.right, max, min));
        else if (root.left != null)
            childMax = dfs(root.left, max, min);
        else if (root.right != null)
            childMax = dfs(root.right, max, min);
        return Math.max(curr, childMax);
    }
}