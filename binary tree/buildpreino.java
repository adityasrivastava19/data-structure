import java.util.*;
public class buildpreino {
    static class node 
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
    static class binarytree
    {
        int indx=-1;
        
           node bulid (int pree[],int in[],int start,int end)
           {
            if(start>end)
            {
                return null;
            }
            Map<Integer,Integer>map=new HashMap<>();
            for(int i=0;i<in.length;i++)
            {
                map.put(in[i],i);
            }
            int val=pree[++indx];
            node root=new node(val);
            int pos=map.get(val);
            root.left=bulid(pree,in,start,pos-1);
            root.right=bulid(pree,in,pos+1,end);
            return root;
           }
    }
    public static void main(String args[])
    {
        int pree[]={1,2,4,5,3,6};
        int in[]={4,2,5,1,3,6};
        binarytree b=new binarytree();
        node root=b.bulid(pree,in,0,in.length-1);
        System.out.println(root.data);
        
        // To print the tree in level order
        Queue<node> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty())
        {
            node curr=q.poll();
            System.out.print(curr.data+" ");
            if(curr.left!=null)
            {
                q.add(curr.left);
            }
            if(curr.right!=null)
            {
                q.add(curr.right);
            }
        }
    }
}
