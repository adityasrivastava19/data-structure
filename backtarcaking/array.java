public class array {
 public static void print(int a[])
 {
    for(int i=0;i<a.length;i++)
    {
        System.out.print(a[i]+" ");
        System.out.println();
    }
 }
public static void hey(int a[],int i,int val)
{
    if(i==a.length)
    {
        print(a);
        return;
    }
    a[i]=val;
    hey(a,i+1,val+1);
    a[i]-=2;
}
    public static void main(String[] args) {
    int a[]=new int [10];
    hey(a,0,1);
    print(a);
}   
}
