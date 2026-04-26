public class mirror {
    static class node 
    {
        int data ;
        node left;
        node right;
        node (int data)
        {
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    public static node mirror(node root)
    {
        if(root==null)
        {
            return null;
        }
        node left=mirror(root.left);
        node right=mirror(root.right);
        root.left=right;
        root.right=left;
        return root;
    }
    public static void inorder(node root)
    {
        if(root==null)
        {
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static node insert(node root,int val)
    {
        if(root==null)
        {
            root=new node(val);
            return root;
        }
        if(root.data>val)
        {
            root.left=insert(root.left,val);
        }
        else
        {
            root.right=insert(root.right,val);
        }
        return root;
    }
    public static void main(String args[])
    {
        int values[]={1,2,3,4,5,6,7};
        node root=null;
        for(int i=0;i<values.length;i++)
        {
            root=insert(root,values[i]);
        }
        inorder(root);
        System.out.println();
        root=mirror(root);
        inorder(root);
    }
}
