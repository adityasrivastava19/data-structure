import java.util.*;
public class lca2 {
    static class node{
        int data;
    node left;
    node right;
    node(int data)
    {
        this.data=data;
        left=null;
        right=null;
    }
    }
    public static  node lca(node root,int n1,int n2)
    {
        if(root==null||root.data==n1||root.data==n2)
        {
            return root;
        }
        node leftlca=lca(root.left,n1,n2);
        node rightlca=lca(root.right,n1,n2);
            if(leftlca!=null && rightlca!=null)
            {
                return root;
            }
        if(leftlca==null)
        {
            return rightlca;
        }
        else 
        {
            return leftlca;
        }
        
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
        int n1=4,n2=5;
        node lca=lca(root, n1, n2);
        System.out.println("lca is "+lca.data);
    }
}
