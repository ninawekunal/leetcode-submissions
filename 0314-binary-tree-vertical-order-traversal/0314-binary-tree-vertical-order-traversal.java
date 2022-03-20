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
    Map<Integer, List<Integer>> map;
    Queue<Pair<TreeNode, Integer>> queue;
    public List<List<Integer>> verticalOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root == null){
            return result;
        }
        map = new HashMap<>();
        queue = new LinkedList<>();
        queue.add(new Pair(root, 0));
        bfs(root);
        
        
        int lowestIndex = Integer.MAX_VALUE;
        int highestIndex = Integer.MIN_VALUE;
        for(int key: map.keySet()){
            lowestIndex = Math.min(key, lowestIndex);
            highestIndex = Math.max(key, highestIndex);
        }
        
        for(int i=lowestIndex; i <= highestIndex; i++){
            result.add(map.get(i));
        }
        return result;
    }
    
    
    public void bfs(TreeNode node){
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i = 0; i < size; i++){
                
                Pair<TreeNode, Integer> currentPair = queue.poll();
                TreeNode currentNode = currentPair.getKey();
                int currentIndex = currentPair.getValue();
                
                if(map.containsKey(currentIndex)){
                    map.get(currentIndex).add(currentNode.val);
                }
                else{
                    List<Integer> values = new ArrayList<>();
                    values.add(currentNode.val);
                    map.put(currentIndex, values);
                }

                if(currentNode.left != null){
                    queue.add(new Pair(currentNode.left, currentIndex - 1));
                }

                if(currentNode.right != null){
                    queue.add(new Pair(currentNode.right, currentIndex + 1));
                }
            }
        }
    }
}