/*
class Node {
    int data;
    Node next;

    Node(int d)
    {
        data = d;
        next = null;
    }
}*/

class Solution {
    public int getSize(Node head) {
            int count = 0;
            Node curr = head;
            while (curr != null) {
                count++;
                curr = curr.next;
            }
            return count;
        }
    public Node goat(int arr[])
    {
        if (arr.length == 0)
                    return null;
        Node head=new Node(arr[0]);
        Node mover=head;
        for(int i=1;i<arr.length;i++)
        {
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }
    public Node segregate(Node head) {
        int size = getSize(head);
        int[] nums= new int[size];
        Node curr = head;
        int i = 0;

        while (curr != null) {
            nums[i] = curr.data;
            curr = curr.next;
            i++;
        }
        int mid=0;

                int low=0;

                int high=nums.length-1;

                while(high>=mid)

                {

                    if(nums[mid]==0)

                    {



                        nums[mid]=nums[low];

                        nums[low]=0;

                        mid++;

                        low++;               

                    }

                    else if(nums[mid]==1)

                    {

                        mid++;

                    }

                    else

                    {



                        nums[mid]=nums[high];

                        nums[high]=2;

                        high--;


                    }

                }
                Node hea =goat(nums);
                return hea;
                

    }
}
