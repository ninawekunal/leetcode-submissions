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
class BSTIterator {
    
    int index;
    ArrayList<Integer> result;
    
    public BSTIterator(TreeNode root) {
        this.result = new ArrayList<>();
        this.index = 0;
        inOrder(root);
        System.out.println("ArrayList is: " + result);
    }
    
    public void inOrder(TreeNode node){
        if(node == null){
            return;
        }
        inOrder(node.left);
        this.result.add(node.val);
        inOrder(node.right);
    }
    
    public int next() {
        System.out.println("index: " + index);
        return result.get(index++);
    }
    
    public boolean hasNext() {
        return index + 1 <= result.size() ? true: false;
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */