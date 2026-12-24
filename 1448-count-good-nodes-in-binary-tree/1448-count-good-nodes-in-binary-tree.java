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
    record Pair(TreeNode node, int max){};
    public int goodNodes(TreeNode root) {
        Stack<Pair> stack = new Stack<>();
        stack.push(new Pair(root, Integer.MIN_VALUE));
        int ans = 0;

        while (!stack.empty()) {
            Pair curr = stack.pop();
            int max = curr.max;
            if (curr.node.val >= max) {
                ans++;
                max = curr.node.val;
            }
            if (curr.node.left != null) {
                stack.push(new Pair(curr.node.left, max));
            }
            if (curr.node.right != null) {
                stack.push(new Pair(curr.node.right, max));
            }
        }
        return ans;        
    }
}