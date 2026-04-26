import java.util.*;
public class stackqueue {
    static class satck{
       static Queue<Integer> q1=new LinkedList<>();
       static  Queue<Integer> q2=new LinkedList<>();
        static boolean isempty()
        {
            return q1.isEmpty()&&q2.isEmpty();
        }
        static int pop()
        {
            int top=-1;
            if(isempty())
            {
                return -1;
            }
            else{
                if(!q1.isEmpty())
                {
                    while(!q1.isEmpty())
                    {
                        top=q1.remove();
                        if(q1.isEmpty())
                        {
                            break;
                        }
                        q2.add(top);
                    }
                }
                else{
                    while(!q2.isEmpty())
                    {
                        top=q2.remove();
                        if(q2.isEmpty())
                        {
                            break;
                        }
                        q1.add(top);
                    }
                }
            }
            return top;
        }
        static void push(int data)
        {
            if(!q1.isEmpty())
            {
                q1.add(data);
            }
            else{
                q2.add(data);
            }
        }
        static int peek()
        {
            int top=-1;
            if(isempty())
            {
                return -1;
            }
            else{
                if(!q1.isEmpty())
                {
                    while(!q1.isEmpty())
                    {
                        top=q1.remove();
                        // if(q1.isEmpty())
                        // {
                        //     break;
                        // }
                        q2.add(top);
                    }
                }
                else{
                    while(!q2.isEmpty())
                    {
                        top=q2.remove();
                        // if(q2.isEmpty())
                        // {
                        //     break;
                        // }
                        q1.add(top);
                    }
                }
            }
            return top;
        }
    }
    public static void main(String args[])
    {
        satck s = new satck();
        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println(s.peek());
        System.out.println(s.pop()); // 3
        System.out.println(s.pop()); // 2
        System.out.println(s.pop()); // 1
        System.out.println(s.pop()); // -1 (stack is empty)
    }
}
