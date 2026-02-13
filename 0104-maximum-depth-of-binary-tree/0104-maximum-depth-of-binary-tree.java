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
    public int maxDepth(TreeNode node) {
        // Base condition
        if (node == null) {
            // null BT doesn't contribute anything to the depth
            return 0;
        }
        int left = maxDepth(node.left);
        int right = maxDepth(node.right);
        // Computational part
        // Combine dfs(left) & dfs(right)
        return 1 + Math.max(left, right);
    }
}