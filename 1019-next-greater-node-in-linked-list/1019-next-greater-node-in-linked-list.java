/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nextLargerNodes(ListNode head) {
        
        
        //Soln 2: Using indexed stack
        ListNode temp = head;
        ArrayList<Integer> nums = new ArrayList<Integer>();
        while(temp != null){
            nums.add(temp.val);
            temp = temp.next;
        }
        
        int[] res = new int[nums.size()];
        Stack<Integer> st = new Stack<Integer>();
        for(int i=0; i<nums.size(); i++){
            
            while(!st.isEmpty() && nums.get(st.peek()) < nums.get(i)){
                res[st.pop()] = nums.get(i);
            }
            
            st.push(i);
        }
        return res;
        
        //Soln 1
        // ListNode temp = head;
        // int len = 0;
        // while(temp != null){
        //     len++;
        //     temp = temp.next;
        // }
        // int[] arr = new int[len];
        // int[] res = new int[len];
        // temp = head;
        // int j = 0;
        // while(temp != null){
        //     arr[j] = temp.val;
        //     temp = temp.next;
        //     j++;
        // }
        // Stack<Integer> st = new Stack<Integer>();
        // int k = len-1;
        // for(int i = arr.length-1;i>=0; i--){
        //     if(st.isEmpty()){
        //         res[k] = 0;
        //     }
        //     else if(!st.isEmpty() && st.peek() > arr[i]){
        //         res[k] = st.peek();
        //     }
        //     else if(!st.isEmpty() && st.peek() < arr[i]){
        //         while(!st.isEmpty() && st.peek() < arr[i]){
        //             st.pop();
        //         }
        //         if(st.isEmpty()){
        //             res[k] = 0;
        //         }
        //         else{
        //             res[k] = st.peek();
        //         }
        //     }
        //     k--;
        //     st.push(arr[i]);
        // }
        // return res;
    }
}