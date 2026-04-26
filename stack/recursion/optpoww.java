import java.util.*;
public class optpoww {
    public static int powww(int x,int n)
    {
        if(n==0)
        {
            return 1;
        }
        int half=powww(x, n/2)*powww(x, n/2);
        if(n%2==0)
        {
            return half;
        }
        return half*x;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        int x=sc.nextInt();
        int n=sc.nextInt();
        System.out.println(powww(x, n));
    }
}
