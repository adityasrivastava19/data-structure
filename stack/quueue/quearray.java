import java.util.*;
public class quearray {
    static class que{
        static int arr[];
        static int rear;
        static int size;
        que (int n)
        {
            arr=new int [n];
            rear=-1;
            size=n;
        }
       static boolean isempty()
       {
        return rear==-1;
       }
       static void add (int data )
       {
        if(rear==size-1)
        {
            System.out.println("Queue is full");
            return;
        }
        else{
            rear++;
            arr[rear]=data;
        }
       }
       static int remove()
       {
        if(isempty())
        {
            System.out.println("queue is empty");
            return -1;
        }
        else{
            int front=arr[0];
            for(int i=0;i<rear;i++)
            {
                arr[i]=arr[i+1];
            }
            rear--;
            return front;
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
            return arr[0];
        }
       }

    }
    public static void main(String args[])
    {
        System.out.println("enter the soxze of the queueu");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        que q=new que(n);
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        System.out.println("Element at front: " + q.peek());
        System.out.println("Removed element: " + q.remove());   
        for(int i:q.arr)
        {
            System.out.print(i + " ");
        }
    }
}
