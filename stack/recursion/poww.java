import java.util.*;
public class poww {
    public static int poww(int x, int n) {
       if(n==0)
       {
        return 1;
       }
       return x*poww(x, n-1);
    }
       public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     System.out.print("enter the base = ");
     int n=sc.nextInt();
     System.out.print("enter the power = ");
     int y=sc.nextInt();
     System.out.println(poww(n, y));  
    }
}
