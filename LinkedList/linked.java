public class linked {
 class Node
 {
    int data;
    Node next;
    public Node(int data)
    {
        this.data=data;
        this.next=null;
    }
 } 
 public static Node head;
 public static Node tail;
 public void  addfrist(int  data)
 {
    Node n =new Node(data);
    if(head==null)
    {
        head=tail=n;
    }
    else{
    n.next=head;
    head=n;}
 }  
 public void addlast(int data)
 {      Node n=new Node(data);
        if(head==null)
        {
            head=tail=n;
        }
        else{
            tail.next=n;
            tail=n;
        }
 }
 public void addindex(int data,int index)
 {
    if(index==0)
    {
        addfrist(data);
    }
    else
    { int i=1;
        Node temp=head;
        Node n=new Node(data);
        while (i<index-1) {
            temp=temp.next;
            i++;
        }
        n.next=temp.next;
        temp.next=n;
    }
 }
 public void removefirst()
 {
    if(head==null)
    {
        System.out.println("ll is empty");
    }
    else if(head==tail)
    {
        head=tail=null;
    }
    head =head.next;
 }
 public void removelast()
 {
    Node temp=head;
    while(temp.next!=tail)
    {
        temp=temp.next;
    }
    temp.next=null;
    tail=temp;
 }
 public void reverse (Node head)
 {
    Node prev=null;
    Node curr=tail=head;
    Node Next;
    while(curr!=null)
    {
        Next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=Next;
    }
        head= prev;
 }
public static int size (Node head)
{
    int i=0;
    Node temp=head;
    while(temp!=null)
    {   i++;
         temp=temp.next;
    }
    return i;
}
 public static void main(String args[])
 {
    linked ll =new linked();
    for(int i=10;i>=1;i--)
    {
        ll.addlast(i);
    }
    // ll.addindex(0, 11);
    // ll.removefirst();
    // ll.removelast();
    // ll.reverse(head);
    System.out.println(ll.size(head));
    Node temp=head;
    while(temp!=null)
    {
        System.out.print(temp.data);
        System.out.print("-> ");
        temp=temp.next;
    }
    System.out.print("null");
    
 }
}
