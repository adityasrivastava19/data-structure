/*The activity selection problem involves selecting the maximum number of non-overlapping 
activities from a given set, 
 where each activity has a defined start and finish time. 
 The constraint is that a single person or resource can only perform one activity at a time, 
 and no two selected activities can overlap */
 //when end time is not sorted then we have to sort it first
import java.util.*;
public class activity1 {
    public static int maxact(int start[], int end[], ArrayList<Integer> ans) {
       int count=1;
       int ab[][]=new int [start.length][3];
        for(int i=0;i<start.length;i++)
        {
            ab[i][0]=i;
            ab[i][1]=start[i];
            ab[i][2]=end[i];
        }
        Arrays.sort(ab,Comparator.comparingInt(o -> o[2]));
        ans.add(ab[0][0]);
        int last=ab[0][2];
        for(int i=1;i<start.length;i++)
        {
            if(ab[i][1]>=last)
            {
                count++;
                ans.add(ab[i][0]);
                last=ab[i][2];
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
    System.out.println("Activities selected: " + ans);
    }
}
