public class search {
 class Node{
    int data;
    Node next;
    public Node(int data)
    {
       this.data=data;
        next=null;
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
 public int ser(int key,Node head)
 {  if(head==null)
    {
        return -1;
    }
    if(head.data==key)
    {
        return 0;
    }
    int idx=ser(key, head.next);
    if(idx==-1)
    {
        return -1;
    }
    else{
        return idx+1;
    }
 }
 public int a(int key)
 {
    return ser(key,head);
 } 
 public int searchh(int key)
 { 
    Node temp=head;
    int i=1;
    while(temp!=null)
    {
        if(temp.data==key)
        {
            return i;
        }
        else{
            temp=temp.next;
            i++;
        }
    }
    return -1;
 }
 public static void main(String[] args) {
    search a=new search();
   a.addfrist(234);
   a.addfrist(114);
   a.addfrist(4323);
   a.addfrist(411);
   a.addfrist(422);
   a.addfrist(5);
//    System.out.println(a.a(5));
System.out.println(a.searchh(0));
 }
}
