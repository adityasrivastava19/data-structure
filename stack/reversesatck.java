import java.util.*;
public class reversesatck {
    public static void insertAtBottom(Stack<Integer> s, int x) {
        if(s.isEmpty()) {
            s.push(x);
            return;
        }
        int top = s.pop();
        insertAtBottom(s, x);
        s.push(top);
    }
   public static Stack<Integer> reverse (Stack<Integer>s)
   {
    if(s.isEmpty()) {
        return s;
    }
    int top = s.pop();
    reverse(s);
    insertAtBottom(s, top);
    return s;   
   }
   public static void main(String args[])
   {
         Stack<Integer> s = new Stack<>();
         s.push(1);
         s.push(2);
         s.push(3);
         s.push(4);
         s.push(5);
         System.out.println("Original Stack: " + s);
         Stack<Integer> reversedStack = reverse(s);
         System.out.println("Reversed Stack: " + reversedStack);
   }
}
