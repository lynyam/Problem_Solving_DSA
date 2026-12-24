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
    record Pair(TreeNode node, int depth){};
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        Stack<Pair> stack = new Stack<>();
        stack.add(new Pair(root, 1));
        int ans = 0;

        while (!stack.empty()) {
            Pair curr = stack.pop();
            ans = Math.max(ans, curr.depth);
            if (curr.node.left != null) {
                stack.add(new Pair(curr.node.left, curr.depth + 1));
            }
            if (curr.node.right != null) {
                stack.add(new Pair(curr.node.right, curr.depth + 1));
            }
        }
        return ans;
    }
}