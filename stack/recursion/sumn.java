import java.util.*;
public class sumn {
    public static int sum(int n)
    {
        if(n==1)
        {
            return 1;
        }
        int sum1=sum(n-1);
        int sum2=n+sum1;
        return sum2;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        System.out.println(sum(n));
    }
}
