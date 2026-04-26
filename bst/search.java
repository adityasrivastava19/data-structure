public class search {
    static class node{
        int data;
        node left;
        node right ;
        node(int data)
        {
            this.data=data;
            this.left=left;
            this.right=right;
        }
    }
    public static node insert(node root,int val)
    {
        if(root==null)
        {
            root=new node (val);
            return root;
        }
        else if (root.data>val)
        {
            root.left=insert(root.left, val);
        }
        else
        {
            root.right=insert(root.right, val);
        }
        return root;
    }
    public static boolean search (node root , int key)
    {
        if(root==null)
        {
            return false;
        }
         if(root.data==key)
        {
            return true;
        }
        else if(root.data>key)
        {
            return search(root.left, key);
        }
        else
        {
            return search(root.right, key);
        }
    }
    public static void main(String args[])
    {
        int values[]={50,40,30,41,70,60,55,45,80};
        node root=null;
        for(int i=0;i<values.length;i++)
        {
            root=insert(root, values[i]);
        }
        int key = 45;
        if(search(root, key))
        {
            System.out.println("found");
        }
        else
        {
            System.out.println("not found");
        }
    }
}
