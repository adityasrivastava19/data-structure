import java.util.*;
public class stackArrayList {
    static class stack{
       static  ArrayList<Integer>list =new ArrayList<>();
        public static boolean isempty()
        {
            return list.size()==0;
        }
        public static void pudh(int data)
        {
            list.add(data);
        }
        public static int pop()
        {
            int top=list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        }
        public static int peek()
        {
            return list.get(list.size()-1);
        }
    }
    public static void main(String args[])
    {
        stack s=new stack();
        s.pudh(1);
        s.pudh(2);
        s.pudh(3);
        s.pudh(4);
        while(!s.isempty())
        {
            System.out.println(s.peek());
            s.pop();
        }   
    }
    
}
