public class stackb {
    static public class node{
        int data;
        node next;
        node (int data)
        {
            this.data=data;
            this.next=null;
        }
        }
    static  class stack{
             static node top=null;
            public static boolean isempty()
            {
                return top==null;
            }
            public static void push(int data)
            { node newnode=new node(data);
                if(isempty())
                {
                    top=newnode;
                    return;
                }
                newnode.next=top;
                top=newnode;
            }
            public static int pop()
            {
                if(isempty())
                {
                    return -1;
                }
                int top1=top.data;
                top=top.next;
                return top1;
            }
            public static int peek ()
            {
                if(isempty())
                {
                    return -1;
                }
                return top.data;
            }
        }
    public static void main(String args[])
    {
        stack s=new stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        while(!s.isempty())
        {
            System.out.println(s.peek());
            s.pop();
        }
    }

}
