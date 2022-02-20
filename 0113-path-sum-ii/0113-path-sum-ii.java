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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        findPath(root, targetSum, new ArrayList<>(), result);
        
        return result;
    }
    public void findPath(TreeNode root, int targetSum, List<Integer> currentPath, List<List<Integer>> result){
        
        
        // base case.
        if(root == null){
            return;
        }
        currentPath.add(root.val);
        // choice 
        if(root.left == null && root.right == null && targetSum - root.val == 0){
            // Valid result
            result.add(currentPath);
            return;
        }
        
        
        findPath(root.left, targetSum - root.val, new ArrayList<>(currentPath), result);
        findPath(root.right, targetSum - root.val, new ArrayList<>(currentPath), result);
        
    }
}