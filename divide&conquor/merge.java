import java.util.*;
public class merge {
    public static void print (int a[])
    {
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
        }
    } public static void merge1(int a[],int si,int mid,int ei)
    {
        int temp[]=new int[ei-si+1];
        int i=si;//left part
        int j=mid+1;//right part
        int k=0;//temp array index
        while(i<=mid && j<=ei)
        {
            if(a[i]<a[j])
            {
                temp[k]=a[i];
                i++;
            }
            else
            {
                temp[k]=a[j];
                j++;
            }
            k++;
        }
        while(i<=mid)
        {
            temp[k++]=a[i++];
        }
        while(j<=ei)
        {
            temp[k++]=a[j++];
        }
        for(int p=0;p<temp.length;p++)
        {
            a[p+si]=temp[p];
        }
    }
    public static void mergesort(int a[],int si,int ei)
    {
        if(si>=ei)
        {
            return;
        }
        int mid=si+(ei-si)/2;
        mergesort(a,si,mid);
        mergesort(a,mid+1,ei);
        merge1(a,si,mid,ei);
    }
    public static void main(String[] args) {
        Scanner ac=new Scanner(System.in);
        int n=ac.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=ac.nextInt();
        }
        mergesort(a, 0, n-1);
        print(a);
        ac.close();
    }
}
