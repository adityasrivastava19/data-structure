public class printrange {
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
    public static node insert(node root,int val)
    {
        if(root==null)
        {
            root=new node (val);
            return root;
        }
        else if(root.data>val)
        {
            root.left=insert(root.left, val);
        }
        else
        {
            root.right=insert(root.right, val);
        }
        return root;
    }
    public static void print(node root,int k1 ,int k2)
    {
        if(root==null)
        {
            return ;
        }
        if(root.data>=k1&& root.data<=k2)
        {
            print(root.left,k1,k2);
            System.out.print(root.data+" ");
            print(root.right, k1, k2);
        }
        else if(root.data<k1)
        {
            print(root.right, k1, k2);
        }
        else
        {
            print(root.left, k1, k2);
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
        int k1=45;
        int k2=75;
        print(root,k1,k2);
    }
}
