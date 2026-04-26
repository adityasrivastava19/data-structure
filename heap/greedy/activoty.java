//when the end time is sorted 
import java.util.*;
public class activoty {
public static int maxact(int start[],int end[],ArrayList<Integer>ans)
{
    int count =1;//addind 0 as the fist activity
    int n=start.length;
    ans.add(0);
    int last=end[0];
    for(int i=1;i<n;i++)
    {
        if(start[i]>=last)
        {
            count++;
            ans.add(i);
            last=end[i];
        }
        
    }
    
    return count;
}
 public static void main(String args[])
 {
    int start[]={1,3,0,5,5,6,8,8};
    int end[]={2,4,6,7,9,9,10,11};
    ArrayList<Integer>ans=new ArrayList<>();
    int count=maxact(start,end,ans);
    System.out.println("Maximum number of activities: " + count);
 }
}
