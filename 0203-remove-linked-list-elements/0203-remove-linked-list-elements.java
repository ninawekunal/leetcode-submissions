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
    public ListNode removeElements(ListNode head, int val) {
		
        if(head==null){
            return head;
        }
        
        ListNode last = new ListNode(0);
        last.next = head;
        ListNode sudoHead = last;
        
		while(head!=null) {
            if(head.val==val){
                last.next = head.next;
            }
            else{
                last = last.next;
            }
            head = head.next;
		}
		return sudoHead.next;
    }
}