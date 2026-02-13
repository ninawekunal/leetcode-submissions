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
    int diameter = Integer.MIN_VALUE;
    public int diameterOfBinaryTree(TreeNode node) {
        dfsHeight(node);
        return diameter;
    }

    private int dfsHeight(TreeNode node) {
        // Find the height of the BT
        if (node == null) {
            // Can't contribute anything to the height
            return 0;
        }
        // if (node.left == null && node.right == null) return 1;
        
        int leftHeight = dfsHeight(node.left);
        int rightHeight = dfsHeight(node.right);

        this.diameter = Math.max(this.diameter, (leftHeight + rightHeight));
        return 1 + Math.max(leftHeight, rightHeight);
    }
}