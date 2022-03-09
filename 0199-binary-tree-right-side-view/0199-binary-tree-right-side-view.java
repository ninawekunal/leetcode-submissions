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
    public List<Integer> rightSideView(TreeNode root) {
        // 1. Iterate over each level
        // 2. Get the last or right most node in that level.
        // 3. Add this last node into our list.
        // BFS -> Visiting each node on each level.
        
        // Time: O(n), Space: O(n)
        List<Integer> result= new ArrayList<>();
        if(root == null){
            return result;
        }
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        
        while(!queue.isEmpty()){
            // We have some elements for processing
            int size = queue.size();
            for(int i=0; i < size; i++){
                TreeNode current = queue.remove();
                if(i == size - 1){
                    result.add(current.val);
                }
                if(current.left != null){
                    queue.add(current.left);
                }
                if(current.right != null){
                    queue.add(current.right);
                }
            }
        }
        
        return result;
        
    }
}