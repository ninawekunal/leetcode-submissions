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
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        // Soln 1
//         int count = 0;
//         int i = 0,j = 0;
//         ListNode t1 = l1, t2 = l2, t3 = null, n = null, temp = null;
//         while(t1!=null){
//             count++;
//             i++;
//             t1 = t1.next;
//         }
//         while(t2!=null){
//             count++;
//             j++;
//             t2 = t2.next;
//         }
//         if(i==0){
//             return l2;
//         }
//         if(j==0){
//             return l1;
//         }
//         System.out.println("count: " + count + " i: " + i + " j: " + j);
//         int a=0,b=0;
//         t1 = l1;
//         t2 = l2;
//         for(int k=0;k<count-1;k++){
//             //System.out.println("t1.val: " + t1.val + " t2.val: " + t2.val);
//             if(t1!=null && t2!=null){
//                 if(t1.val<t2.val){
//                     n = t1;
//                     t1 = t1.next;
//                 }
//                 else{
//                     n = t2;
//                     t2 = t2.next;
//                 }
                
//                 if(t3==null){
//                     t3 = n;
//                     temp = t3;
//                     t3.next = null;
//                 }
//                 else{
//                     t3.next = n;
//                     t3 = t3.next;
//                 }
                
                
//             }
//             else{
//                 break;
//             }
//         }
//         System.out.println("t3: " + t3.val);
//         while(t1!=null){
//             System.out.println("inside here");
//             System.out.println("t1: " + t1.val);
//             if(t3==null){
//                 t3 = t1;
//                 temp = t3;
//                 t3.next = null;
//             }
//             else{
//                 t3.next = t1;
//                 t3 = t3.next;
//             }
            
//             if(t1.next==null){
//                 break;
//             }
//             t1 = t1.next;
//         }
//         while(t2!=null){
//             if(t3==null){
//                 t3 = t2;
//                 temp = t3;
//                 t3.next = null;
//             }
//             else{
//                 t3.next = t2;
//                 t3 = t3.next;
//             }
//             t2 = t2.next;
//         }
        
//         return temp;
        
        
        // Soln 2:
        
        
        ListNode t1 = l1, t2 = l2, cur = new ListNode(0), t3= cur;
        if(t1==null){
            return l2;
        }
        if(t2==null){
            return l1;
        }
        while(t1!=null && t2!=null){
            if(t1.val<t2.val){
                t3.next = t1;
                t1 = t1.next;
            }
            else{
                t3.next = t2;
                t2 = t2.next;
            }
            t3 = t3.next;
        }
        while(t1!=null){
            t3.next = t1;
            t3 = t3.next;
            t1 = t1.next;
        }
        while(t2!=null){
            t3.next = t2;
            t3 = t3.next;
            t2 = t2.next;
        }
        
        return cur.next;
        
    }
}