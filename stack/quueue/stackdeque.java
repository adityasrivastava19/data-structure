//stack using deque java collection frame work 
import java.util.*;
public class stackdeque {
    static class stack{
        static Deque<Integer>deque=new LinkedList<>();
        static boolean isempty()
        {
            return deque.isEmpty();
        }
        static void push(int data)
        {
            deque.addLast(data);
        }
        static int pop()
        {
            if(deque.isEmpty())
            {
                System.out.println("Stack is empty");
                return -1;
            }
            else{
                return deque.removeLast();
            }
        }
        static int peek()
        {
            if(deque.isEmpty())
            {
                System.out.println("Stack is empty");
                return -1;
            }
            else{
                return deque.getLast();
            }
        }
    }
    public static void main(String args[])
    {
        stack s = new stack();
        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println(s.pop()); // 3
        System.out.println(s.peek()); // 2
        System.out.println(s.pop()); // 2
        System.out.println(s.peek()); // 1
        System.out.println(s.pop()); // 1
        System.out.println(s.isempty()); // true
    }
}
