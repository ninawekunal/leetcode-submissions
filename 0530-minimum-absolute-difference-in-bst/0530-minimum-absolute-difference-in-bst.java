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
    
    List<Integer> sortedTree = new ArrayList<>();
    public int getMinimumDifference(TreeNode root) {
        inOrderDfs(root); // fill the sortedTree list
        int minDifference = Integer.MAX_VALUE;

        for (int i = 1; i < sortedTree.size(); i++) {
            int current = sortedTree.get(i);
            int prev = sortedTree.get(i-1);
            int diff = Math.abs(current - prev);
            minDifference = Math.min(minDifference, diff);
        }

        return minDifference;
    }

    private void inOrderDfs(TreeNode node) {
        if (node == null) return;
        inOrderDfs(node.left);
        sortedTree.add(node.val);
        inOrderDfs(node.right);
    }
}