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
    int targetSum;
    public boolean hasPathSum(TreeNode node, int targetSum) {
        // this contract tells us that if there exists a path from root to leaf, that goes through this node where sum of the path = targetSum
        // Base condition? 
        if (node == null) return false;
        this.targetSum = targetSum;
        return dfs(node, 0);
    }
    private boolean dfs(TreeNode node, int currentSum) {
        if (node == null) return false;
        currentSum += node.val;
        if (node.left == null && node.right == null) {
            // Leaf node.
            return currentSum == targetSum ? true: false;
        }
        return dfs(node.left, currentSum) || dfs(node.right, currentSum);
    }
}