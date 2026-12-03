/* Structure of a Linked List Node
class Node {
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}*/

class Solution {
    Node divide(Node head) {
           Node even=new Node(0);
           Node odd=new Node(0);
           Node e=even;
           Node o=odd;
           while(head!=null)
           {
               if(head.data%2==0)
               {
                   e.next=new Node(head.data);
                   e=e.next;
               }
               else
               {
                   o.next=new Node(head.data);
                   o=o.next;
               }
               head=head.next;
           }
          
           e.next=odd.next;
           return even.next;
        
    }
}
