public class palidrome {
  class Node{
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
  public void print(Node head)
  {
    Node temp=head;
    while(temp!=null)
    {
        System.out.print(temp.data+" ->");
        temp=temp.next;
    }
    System.out.print(" null");
  }
  public void addlast(int data)
  {
        Node n=new Node(data);
        if(head==null)
        {
            head=tail=n;
        }
        else{
            tail.next=n;
            tail=n;
        }
  }
  public Node find(Node head)
  {
    Node slow=head;
    Node fast=head;
    while(fast!=null&&fast.next!=null)
    {
        slow=slow.next;
        fast=fast.next.next;
    }
    return slow;
  }
  public boolean palidrome1(Node head)
  {//finding the mid
    Node mid=find(head);
    //reversing the right parrt
    Node prev=null;
    Node curr =mid;
    Node Next;
    while(curr!=null)
    {
        Next=curr.next;;
        curr.next=prev;
        prev=curr;
        curr=Next;
    }
    //checking the palindrome
    Node right=prev;//head for right
    Node left=head;
    while(right!=null)
    {
        if(right.data!=left.data)
        {
            return false;
        }
        else{
            right=right.next;
            left=left.next;
        }
    }
    return true;
  }
  public static void main(String args[])
  {
    palidrome ll=new palidrome();
    ll.addlast(1);
    ll.addlast(2);
    ll.addlast(2);
    ll.addlast(1);
    System.out.println(ll.palidrome1(head));
  }
}
