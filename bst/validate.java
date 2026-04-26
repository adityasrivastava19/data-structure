public class validate {
    static class node 
    {
        int data;
        node left;
        node right;
        node (int data)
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
    public static boolean valid(node root,node min,node max)
    {
        if(root==null )
        {
            return true ;
        }
        if(min!=null&&root.data<=min.data)
        {
            return false ;
        }
        else if(max!=null&&root.data>=max.data)
        {
            return false ;
        }
        return valid(root.left,min,root)&&valid(root.right,root,max);
    }
    public static void main(String args[])
    {
        int values[]={8,5,3,6,10,11,14};
        node root=null;
        for(int i=0;i<values.length;i++)
        {
            root=insert(root,values[i]);
        }
        if(valid(root,null,null))
        {
            System.out.println("valid bst");
        }
        else
        {
            System.out.println("not a valid bst");
        }
    }
}
