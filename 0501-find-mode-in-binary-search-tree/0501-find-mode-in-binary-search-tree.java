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
    int max = Integer.MIN_VALUE;
    int count = 1;
    TreeNode prev = null;
    public int[] findMode(TreeNode root) {
        List<Integer> modes = new ArrayList<Integer>();
        
        traverse(root, modes);
        
        int[] res = new int[modes.size()];
        for(int i=0;i<modes.size();i++){
            res[i] = modes.get(i);
        }
        return res;
    }
    
    public void traverse(TreeNode node, List<Integer> modes){
        if(node == null) return;
        
        traverse(node.left, modes);
        
        if(prev != null){
            if(prev.val == node.val){
                count++;
            }else{
                count = 1;
            }
        }
        
        if(count > max){
            max = count;
            modes.clear();
            modes.add(node.val);
        }
        else if(count == max){
            modes.add(node.val);
        }
        
        prev = node;
        
        traverse(node.right, modes);
    }
}