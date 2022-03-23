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
    // Time: O(nlogn)  -> Space: O(n)  
    List<Location> locationList;
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        
        List<List<Integer>> result = new ArrayList<>();
        if(root == null){
            return result;
        }
        
        locationList = new ArrayList<>();
        dfs(root, 0, 0);
        Collections.sort(locationList);
        int x = locationList.get(0).x;
        result.add(new ArrayList<>());
        
        for(Location location: locationList){
            if(x != location.x){
                x = location.x;
                result.add(new ArrayList<>());
            }
            int size = result.size();
            result.get(size - 1).add(location.val);
        }
        return result;
        
    }
    
    private void dfs(TreeNode root, int x, int y){
        if(root != null){
            this.locationList.add(new Location(root.val, x, y));
            dfs(root.left, x - 1, y - 1);      //left
            dfs(root.right, x + 1, y - 1);     //right
        }
    }
    
    
    class Location implements Comparable<Location>{
        int x, y, val;
        public Location(int val, int x, int y){
            this.x = x;
            this.y = y;
            this.val = val;
        }
        
        @Override
        public int compareTo(Location l2){
            if(this.x != l2.x){
                return Integer.compare(this.x, l2.x);
            }
            if(this.y != l2.y){
                return Integer.compare(l2.y, this.y);
            }
            else{
                return Integer.compare(this.val, l2.val);
            }
        }
        
        @Override
        public String toString(){
            return "(" + this.x + "," + this.y + ") -> " + this.val;
        }
    }
}