public class delete {
static class node 
{
    int data;
    node left ;
    node right;
    node (int data)
    {
        this.data=data;
        this.left=null;
        this.right=null;
    }} 
public static node delete(node root,int val)
    {
        if (root==null)
        {
            return null;
            
        }
        if(root.data>val)
        {
            root.left=delete(root.left, val);
        }
        else if(root.data<val)
        {
           root.right= delete(root.right,val);
        }
        else
        {
            //case  1 leaf node 
            if(root.left==null && root.right==null)
            {
                return null;
            }
            //case 2 one node 
            else if(root.left==null)
            {
                return root.right;

            }
            else if(root.right==null)
            {
                return root.left;
            }
            //case 3 twoo node 
            else 
            {
                node is=find(root.right);
                root.data=is.data;
                root.right=delete(root.right,is.data);
            }
        }
         return root;
    } 
    public static  node find (node root)
    {
        while(root.left!=null)
        {
            root=root.left;

        }
        return root;
    }
  public static node insert(node root ,int val)
  {
    if(root==null)
    {
        root=new node(val);
        return root;
    }
    else if(root.data>val)
    {
        root.left=insert(root.left,val);
    }
    else
    {
        root.right=insert(root.right,val);
    }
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
       public static void main(String args[])
    {
         
        int values[]={50,40,30,41,70,60,55,45,80};
        node root=null;
        for(int i=0;i<values.length;i++)
        {
            root=insert(root, values[i]);
        }
        inorder(root);
        System.out.println();
        root=delete(root, 50);
        inorder(root);
    } 
}
