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
        ListNode m=new ListNode(0);
        m.next=head;
        ListNode mn=m;
        
        while(m!=null&&m.next!=null)
        {
            if(m.next.val==val)
            {
                m.next=m.next.next;
            }
            else
            {
                 m=m.next;
            }
        }
        
      return mn.next;  
    }
}
