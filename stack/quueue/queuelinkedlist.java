import java.util.*;
public class queuelinkedlist {
    static class node
    {
        int data;
        node next;
        node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }
    static class que
    {
       static node front ;
        static node rear;
        que()
        {
            front =null;
            rear=null;
        }
        static boolean isempty()
        {
            return front == null;
        }
        static void add(int data)
        {
            node newn=new node(data);
            if(isempty())
            {
                front=rear=newn;
            }
            else{
                rear.next=newn;
                rear=newn;
            }
        }
        static int remove()
        {
            if(isempty())
            {
                System.out.println("queue is empty ");
                return -1;
            }
            else
            {
                int fr =front.data;
                front=front.next;
                if(front == null) {
                    rear = null; // If the queue becomes empty, set rear to null
                }
                return fr;
            }
        }
        static int peek ()
        {
            if(isempty())
            {
                System.out.println("Queue is empty");
                return -1;
            }
            else{
                return front.data;
            }
        }
    }
    public static void print(node head)
    {
        node temp = head;
        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String args[])
    {
        que q=new que();
        q.add(10);
        q.add(20);
        q.add(30); 
       print(q.front);
        // System.out.println("Removed: " + q.remove());
        // print(q.front);
        // System.out.println("Peek: " + q.peek());
        // System.out.println("Removed: " + q.remove());
        // print(q.front);
        // System.out.println("Removed: " + q.remove());
        // print(q.front);
        // System.out.println("Peek: " + q.peek());
    }
}
