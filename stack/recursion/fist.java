import java.util.*;
public class fist {
     public static int fir(int a[],int key,int i)
     { if(i==a.length)
        {
            return -1;
        }
        if(a[i]==key)
        {
            return i;
        }  
        return fir(a,key,i+1);
     }
     public static void main(String args[])
     {
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println(fir(a, 4, 0));
     }
}
