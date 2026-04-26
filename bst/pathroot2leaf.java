import java.util.*;
public class pathroot2leaf {
    
    static class node
    {
        int data;
        node left;
        node right;
        node(int data)
        {
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    public static node insert(node root,int data)
    {
        if(root==null)
        {
            root=new node(data);
            return root;
        }
        if(data<root.data)
        {
            root.left=insert(root.left,data);
        }
        else
        {
            root.right=insert(root.right,data);
        }
        return root;
    }
    public static void print(node root,ArrayList<Integer>path)
    {
        if(root==null)
        {
            return ;
        }
        path.add(root.data);
        if(root.left==null&&root.right==null)
        {
            for(int i=0;i<path.size();i++)
            {
                System.out.print(path.get(i)+" ");
            }
            System.out.println();
        }
        print(root.left,path);
        print(root.right,path);
        path.remove(path.size()-1);
    }

    public static void main(String args[])
    {
        int values[]={8,5,3,6,10,11,14};
        node root=null;
        for(int i=0;i<values.length;i++)
        {
            root=insert(root,values[i]);
        }
        ArrayList<Integer>path=new ArrayList<>();
        print(root,path);
    }
}
