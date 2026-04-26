import java.util.*;
public class feb {
public static int feb(int n)
{
    if(n==0)
    {
        return 0;
    }
    else if(n==1)
    {
        return 1;
    }
    int feb1=feb(n-1);
    int feb2=feb(n-2);
    int feb=feb1+feb2;
    return feb;
}
  public static void main(String args[])
  {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    System.out.println(feb(n));
  }   
}
