//brute force approach to build a binary tree from preorder and inorder traversal arrays
import java.util.*;
public class bulidprepost {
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
        node build(int pree[],int in[] ,int strat,int end)
        { if(strat>end)
            {
                return null;
            }
            int val=pree[++indx];
            node root=new node(val);
            int pos=find(in,val);
            root.left=build(pree,in,strat,pos-1);
            root.right=build(pree,in,pos+1,end);
            return root;
        }
        
       
    }
    public static int find(int in[],int data)
    {
        for(int i=0;i<in.length;i++)
        {
            if(in[i]==data)
            {
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[])
    {
        int pree[]={1,2,4,5,3,6};
        int in[]={4,2,5,1,3,6};
        binarytree b=new binarytree();
        node root=b.build(pree,in,0,in.length-1);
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
