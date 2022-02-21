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
    public int kthSmallest(TreeNode root, int k) {
        int[] nums = new int[2];
        findKthSmallestElement(root, k, nums);
        
        return nums[1];
    }
    
    // nums[] -> 0 -> currentCount of path, 1 -> result found
    public void findKthSmallestElement(TreeNode root, int k, int[] nums){
        if(root == null){
            return;
        }
        
        findKthSmallestElement(root.left, k, nums);
        if(++nums[0] == k){
            nums[1] = root.val;
            return;
        }
        findKthSmallestElement(root.right, k, nums);
        
    }
}