import java.util.*;
public class circularque {
    static class que{
        static int arr[];
        static int  front;
        static int rear;
        static int size;
        que (int n)
        {
            arr=new int [n];
            front=-1;
            rear=-1;
            size=n;
        }
        static boolean isempty()
        {
            return front==-1;
        }
        static boolean isfull()
        {
            return (rear+1)%size==front;
        }
        static void add(int data)
        {
            if(isfull()){
                System.out.println("queue is full ");
                return ;
            }
            if(front==-1)
            {
                front=0;
            }
            rear=(rear+1)%size;
            arr[rear]=data;
        }
        static int remove()
        {
            if(isempty())
            {
                System.out.println("queu os empty");
                return -1;
            }
            int fr=arr[front];
            if(front==rear)
            {
                front=rear=-1;
            }
            else{
                front=(front+1)%size;
            }
            return fr;
        }
        static int peek()
        {
            if(isempty())
            {
                System.out.println("Queue is empty");
                return -1;
            }
            else{
                return arr[front];
            }
        }
    }
    public static void main(String args[])
    {
        System.out.println("enter the size of the queue");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        que q=new que(n);
        q.add(10);
        q.add(20);

        System.out.println(q.peek());
        System.out.println(q.remove());
        System.out.println(q.peek());
        sc.close();
    }
}
