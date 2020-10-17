/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution {
    public void deleteNode(ListNode node) {
            
        // To do this, we just copy the value from the next node and delete the next node.
        
        node.val = node.next.val;
        node.next = node.next.next;
        
        
    }
}