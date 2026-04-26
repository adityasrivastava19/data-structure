import java.util.*;
public class arrmax {
    public static void main(String[] args) {
        ArrayList<Integer>arr=new ArrayList<>();
        arr.add(2);
        arr.add(7);
        arr.add(9);
        arr.add(100);
        arr.add(1000);
        arr.add(20000);
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.size();i++)
        {
            if(max<arr.get(i))
            {
                max=arr.get(i);
            }
        }
        System.out.println(max);
        Collections.sort(arr);
        System.out.println(arr);
        Collections.sort(arr,Collections.reverseOrder());
        System.out.println(arr);
    }
}
