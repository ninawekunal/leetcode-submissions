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
    public int getDecimalValue(ListNode head) {
        ListNode temp = head;
        int size = 0;
        while(temp!=null) {
        	size++;
        	temp = temp.next;
        }
        int res = 0;
        temp = head;
        size = size-1;
        while(temp!=null) {
        	int data = temp.val;
        	if(data==1) {
        		res = (int) (res + Math.pow(2, size));
                System.out.println("res: " + res + " size: " + size);
        	}
        	size--;
        	temp = temp.next;
        }
        return res;
    }
}