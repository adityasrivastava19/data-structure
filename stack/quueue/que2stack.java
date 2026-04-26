import java.util.*;
public class que2stack {
    static class que{
       static  Stack <Integer> s1=new Stack<>();
         static Stack<Integer> s2 =new Stack<>();
        //approch that push if off oder of n
        static boolean isempty()
        {
            return s1.isEmpty();
        }
        static void add(int data)
        {
            if(s1.isEmpty())
            {
                s1.push(data);
            }
            else{
                while(!s1.isEmpty())
                {
                    s2.push(s1.pop());
                }
                s1.push(data);
                while(!s2.isEmpty())
                {
                    s1.push(s2.pop());
                }
            }
        }
        static int remove()
        {
            if(s1.isEmpty())
            {
                System.out.println("Queue is empty");
                return -1;
            }
            else{
                return s1.pop();
            }
        }
        static int  peek()
        {
            if(s1.isEmpty())
            {
                System.out.println("Queue is empty");
                return -1;
            }
            else{
                return s1.peek();
            }
        }
    }
    static public void main(String args[])
    {
        que q = new que();
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove()); // 1
        System.out.println(q.peek());    // 2
        System.out.println(q.remove()); // 2
        System.out.println(q.remove()); // 3
        System.out.println(q.isempty()); // true
        System.out.println(q.remove()); // Queue is empty, returns -1
    }
}
