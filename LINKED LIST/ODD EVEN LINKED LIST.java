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
    public ListNode oddEvenList(ListNode head) {
     ListNode heads=new ListNode(0);
     ListNode hea=new ListNode(0);
     ListNode m=heads;
     ListNode n=hea;
     int pos=1;
     while(head!=null)
     {
        if(pos%2==0)
        {
            m.next=new ListNode(head.val);
            m=m.next;
            pos++;
        }
        else
        {
            n.next=new ListNode(head.val);
            n=n.next;
            pos++;
        }
        head=head.next;
     }
     n.next=null;
     n.next=heads.next;
     return hea.next;

        
    }
}
