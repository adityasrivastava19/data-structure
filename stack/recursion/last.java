import java.util.*;
public class last {
    public static int las(int a[],int key,int i)
    {   if(i==a.length)
        {
            return -1;
        }
        int found=las(a, key, i+1);
        if(found!=-1)
        {
            return found;
        }    
        if(a[i]==key)
        {
            return i;
        }
        return found;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println(las(a, 1, 0));
        sc.close();
    }
}
