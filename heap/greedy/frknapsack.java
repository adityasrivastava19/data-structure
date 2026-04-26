import java.util.*;
public class frknapsack {
    public static int knapsack(int w,int v[],int wt[])
    {
        int fnal=0;
        int cap=w;
        double ratio[][]=new double[v.length][2];
        for(int i=0;i<v.length;i++)
        {
            ratio[i][0]=i;
            ratio[i][1]=(double)v[i]/wt[i];
        }
        Arrays.sort(ratio,Comparator.comparingDouble(o -> o[1]));
        for(int i=ratio.length-1;i>=0;i--)
        {
            int index=(int)ratio[i][0];
            if(cap>=wt[index])
            {
                cap-=wt[index];
                fnal+=v[index];
            }
            else
            {
                fnal+=(cap*ratio[i][1]);
                break;
            }
        }
        return fnal;
    }
    public static void main(String args[])
    {
        int v[]={60,100,120};
        int wt[]={10,20,30};
        int w=50;
        System.out.println(knapsack(w,v,wt));
        // Output: 240.0
    }
}
