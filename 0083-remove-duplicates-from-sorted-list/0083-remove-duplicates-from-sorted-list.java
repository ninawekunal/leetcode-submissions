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
    public ListNode deleteDuplicates(ListNode head) {
        
        ListNode temp = head;
        int toCheck;
        while(temp!=null){
            toCheck = temp.val;
            ListNode t = temp;
            while(t.next!=null && t.next.val == toCheck){
                t = t.next;
            }
            // System.out.println("check val: " + temp.val + " replace: " + t.next.val);
            temp.next = t.next;
            temp = temp.next;
        }
        return head;
    }
}