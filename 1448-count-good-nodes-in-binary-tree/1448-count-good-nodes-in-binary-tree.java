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
    public int goodNodes(TreeNode root) {
        return dfs(root, Integer.MIN_VALUE);
    }

    public int dfs(TreeNode root, int maxSoFar) {
        if (root == null) return 0;
        return (root.val >= maxSoFar ? 1 : 0) + dfs(root.left, Math.max(root.val, maxSoFar)) 
        + dfs(root.right, Math.max(root.val, maxSoFar));
    }
}