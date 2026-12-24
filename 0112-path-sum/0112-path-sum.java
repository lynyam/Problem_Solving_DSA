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
    record Pair(TreeNode node, int sum){};
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;
        Stack<Pair> stack = new Stack<>();
        stack.push(new Pair(root, root.val));
        while (!stack.empty()) {
            Pair curr = stack.pop();
            if (curr.node.left == null &&
                curr.node.right == null && curr.sum == targetSum)
                return true;
            if (curr.node.left != null) 
                stack.push(new Pair(curr.node.left, curr.sum + curr.node.left.val));
            if (curr.node.right != null) 
                stack.push(new Pair(curr.node.right, curr.sum + curr.node.right.val));
            
        }
        return false;
    }
}