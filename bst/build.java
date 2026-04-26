 public class build
 {   
    static class node{
        int data ;
        node left ;
        node right ;
        node (int data )
        {
            this.data=data;
            this.left=left;
            this.right=right;
        }
    }
    public static node insert(node root ,int val)
    {
        if(root ==null)
        {
            root=new node(val);
            return root ;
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
    public static void inorder(node root)
    {
        if(root==null)
        {
            return ;
        }
        inorder(root.left);
        System.out.println(root.data+" ");
        inorder(root.right);
    }
    
        public static void main(String[] args) {
           int values[]={50,40,30,41,70,60,55,45,80};
           node root=null;
           for(int i=0;i<values.length;i++)
           {
            root=insert(root, values[i]);
           }
              inorder(root);
        }
 }