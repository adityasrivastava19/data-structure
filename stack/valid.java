import java.util.*;
public class valid {
    public static boolean is(String str)
    { Stack<Character>s=new Stack<>();
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(ch=='('||ch=='{'||ch=='[')
            {
                s.push(ch);
            }
            else if(ch==')'||ch=='}'||ch==']')
            {
                if(s.isEmpty())return false;
                char top=s.peek();
                if((ch==')' && top=='(') || (ch=='}' && top=='{') || (ch==']' && top=='['))
                {
                    s.pop();
                }
            }
        }
        if(s.isEmpty())return true;
        return false;
            
    }
    public static void main(String args[])
    { while(true){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string to check for valid parentheses:");
        String str = sc.nextLine();
        boolean isValid = is(str);
        if(isValid) {
            System.out.println("The string has valid parentheses.");
        } else {
            System.out.println("The string has invalid parentheses.");
        }
        System.out.println("Do you want to check another string? (yes/no)");
        String response = sc.nextLine();
        if(!response.equalsIgnoreCase("yes")) {
            break;
        }   
    }

    }
}
