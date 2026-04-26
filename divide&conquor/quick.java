import java.util.*;
public class quick {
    public static void print (int a[])
    {
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
public static int part(int a[],int si ,int ei)
{ int pivot = a[ei];
    int i=si-1;
    for(int j=si;j<ei;j++)
    {
        if(a[j]<=pivot)
        {
            i++;
            //swap
            int temp = a[i];
            a[i] = a[j];
            a[j]=temp;
        }
    }
    i++;
    int temp=pivot;
    a[ei]=a[i];
    a[i]=temp;
    return i;
}
public static void quicksort(int a[],int si,int ei)
{
    if(si>=ei)
    {
        return;
    }
    int pidx=part(a, si, ei);
    quicksort(a, si, pidx-1);
    quicksort(a, pidx+1, ei);
}
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in); 
       int n=sc.nextInt();
       int a[]=new int[n];;
       for(int i=0;i<n;i++)
       {
        a[i]=sc.nextInt();
       }
       quicksort(a, 0, n-1);
       print(a);
       sc.close();
    } 
}
