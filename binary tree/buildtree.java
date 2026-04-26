public class buildtree {
static  class node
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
static  class binary{
    static int idx=-1;
    public node bulid(int node[])
    {
        idx++;
        if(node[idx]==-1)
        {
            return null;
        }
        node newnode=new node(node[idx]);
        newnode.left=bulid(node);
        newnode.right=bulid(node);
        return newnode;
    }
}
public static void main(String args[])
{
    int node[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
    binary b=new binary();
    node root=b.bulid(node);
    System.out.println(root.data);
  
}
}
