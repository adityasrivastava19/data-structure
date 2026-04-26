//recursive approach to print all nodes at k level
import java.util.*;
public class ktlevel {
    static class node{
        int data ;
        node left ;
        node right ;
        node(int data)
        {
            this.data=data;
            left=null;
            right=null;
        }
    }
    public static void klevel(node root,int k,int level)
    {
        if(root==null)
        {
            return;
        }
        if (level==k)
         {
           System.out.print(root.data+" "); 
           return;
        }
        klevel(root.left, k, level+1);
        klevel(root.right, k, level+1);

    }
    public static void main(String args[])
    {
        node root=new node(1);
        root.left = new node(2);
        root.right = new node(3);
        root.left.left = new node(4);
        root.left.right = new node(5);
        root.right.left = new node(6);
        root.right.right = new node(7);
        int k=2;
        klevel(root, k, 0);
    }
}
