public class cycle {
     static class Node{
        int data;
        Node next;
        public Node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    
    
    public static void main(String[] args) {
       head =new Node(1);
       head.next=new Node(2);
       head.next.next=new Node(3);
       head.next.next.next=head;
       cycle ll=new cycle();
       Node temp=head;
        while(temp!=null)
        {
            System.out.println(temp.data);
            temp=temp.next;
        }

    }
}
