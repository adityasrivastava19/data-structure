import java.util.*;
public class arraylist {
    public static void main(String args[])
    {
        ArrayList<Integer>arr=new ArrayList<>();
        for(int i=0;i<10;i++)
        {
            arr.add(i);
        }
        System.out.println(arr);
        System.out.println(arr.get(7));
        arr.remove(4);
        System.out.println(arr);
        System.out.println(arr.contains(5));

        System.out.println(arr.size());
        for(int i=0;i<arr.size();i++)
        {
            System.out.print(arr.get(i));
        }
        System.out.println();
        for(int i=arr.size()-1;i>=0;i--)
        {
            System.out.print(arr.get(i));
        }
    }
}
