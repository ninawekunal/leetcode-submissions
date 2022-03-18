/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
        TreeNode successor = null;
        
        TreeNode node = root;
        
        while(node != null){
            if(p.val >= node.val){
                node = node.right;
            }
            else{
                successor = node;
                node = node.left;
            }
        }
        return successor;
    }
}