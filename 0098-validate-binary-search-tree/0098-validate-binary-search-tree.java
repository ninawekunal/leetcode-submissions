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
    public boolean isValidBST(TreeNode node) {
        return dfs(node, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean dfs(TreeNode node, long min, long max) {
        // contract - this tells us that the subTree at this node is valid or not.
        // Base condition
        if (node == null) {
            // if node is null, tree is valid.
            return true;
        }
        if (node.val >= max || node.val <= min) return false;
        // Check if the tree is valid on the left and right
        return dfs(node.left, min, node.val) && dfs(node.right, node.val, max);
    }
}