import java.util.*;
public class increasing {
    public static void in(int n)
    { if(n==1)
        {
            return;
        }
     in(n-1);
     System.out.println(n);   
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        in(n);
    }
}
