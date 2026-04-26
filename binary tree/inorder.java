public class inorder {
    static class  node 
    {
        int data;
        node left;
        node right;
        public node(int data)
        {
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    static class binaytree{
        int index=-1;
        node buildtree(int arr[])
        {
            index++;
            if(index>=arr.length || arr[index]==-1)
            {
                return null;
            }
            node newnode=new node(arr[index]);
            newnode.left=buildtree(arr);
            newnode.right=buildtree(arr);
            return newnode;
        }
        public void inorder(node root)
        {
            if(root==null)
            { 
                System.out.print(-1+" ");
                return ;
            }
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }
    }
    public static void main(String args[])
    {
        int arr[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        binaytree bt=new binaytree();
        node root=bt.buildtree(arr);
        bt.inorder(root);
    }
}
