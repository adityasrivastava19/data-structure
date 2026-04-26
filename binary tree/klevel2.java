//ittrative approach zero based indexing
import java.util.*;
public class klevel2 {
    static class node{
        int data;
        node left ;
        node right;
        node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public static void klevel(node root,int k)
    {
        Queue<node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        int i=0;
        while(!q.isEmpty())
        {
            node curr=q.remove();
            if(curr==null)
            {
                if(q.isEmpty())
                {
                    break;
                }
                else{
                    q.add(null);
                    i++;
                }
            }
            else{
                if(i==k)
                {
                    System.out.print(curr.data+" ");
                }
                if(curr.left!=null)
                {
                    q.add(curr.left);
                }
                if(curr.right!=null)
                {
                    q.add(curr.right);
                }
                
            }
        }
    }
    public static void main(String args[])
    {
        node root = new node(1);
        root.left = new node(2);
        root.right = new node(3);
        root.left.left = new node(4);
        root.left.right = new node(5);
        root.right.left = new node(6);
        root.right.right = new node(7);
        int k = 2;
        klevel(root,k);
    }
}
