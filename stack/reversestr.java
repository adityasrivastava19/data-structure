import java.util.*;
public class reversestr {
    public static String reverse(String str)
    {
    Stack<Character>s=new Stack<>();
    for(int i=0;i<str.length();i++)
    {
        s.push(str.charAt(i));
    }
    StringBuilder rever =new StringBuilder();
    while(!s.isEmpty())
    {
        rever.append(s.pop());
    }
    return rever.toString();
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string to reverse:");
        String str = sc.nextLine();
        String reversedStr = reverse(str);
        System.out.println("Reversed string: " + reversedStr);
    }
}
  

