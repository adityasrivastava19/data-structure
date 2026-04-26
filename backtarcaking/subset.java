import java.util.*;
public class subset {
   public static void set(String str,String ans,int i)
   {
    //base
    if(i==str.length())
    {
        System.out.println(ans);
        return;
    }
    //yes
    set(str, ans+str.charAt(i),i+1);
    //no
    set(str, ans, i+1);
   }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        set(str, "", 0);
    }
}
