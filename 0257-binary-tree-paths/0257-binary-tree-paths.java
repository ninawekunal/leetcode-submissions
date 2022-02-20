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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> result = new ArrayList<String>();
        
        findPath(root, new StringBuilder(), result);
        return result;
    }
    
    public void findPath(TreeNode root, StringBuilder currentPath, List<String> result){
        if(root == null){
            currentPath.deleteCharAt(currentPath.length() - 1);
            return;         // base case
        }
        currentPath.append(root.val);
        // choice
        if(root.left == null && root.right == null){
            result.add(currentPath.toString());
            return;
        }
        currentPath.append("->");
        findPath(root.left, new StringBuilder(currentPath), result);
        findPath(root.right, new StringBuilder(currentPath), result);
        
    }
}