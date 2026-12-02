/*
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/
class Solution {
    public Node insertAtEnd(Node head, int x) {
        // code here
        Node nn =new Node(0);
        nn.next=head;
        Node temp=nn;
        while(temp.next!=null)
        {
            temp=temp.next;
        }
        temp.next=new Node(x);
        return nn.next;
    }
}
