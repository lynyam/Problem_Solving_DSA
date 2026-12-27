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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        if (root1 == null || root2 == null) return false;
        return dfs(root1).toString().equals(dfs(root2).toString());
    }

    public StringBuilder dfs(TreeNode root) {
        if (root == null) return new StringBuilder();
        if (root.left == null && root.right == null)
            return new StringBuilder().append("#").append(root.val);
        return new StringBuilder().append(dfs(root.left)).append(dfs(root.right));
    }
}