
public class kthansator {
 static class node
 {
    int data ;
    node right ;
    node left ;
    node (int data )
    {
        this.data = data ;
        this.right = null ;
        this.left = null ;
    }
 } 
 public static int kth(node root ,int k,int n)
 {
    if(root==null)
    {
        return -1;
    }
    if(root.data==n)
    {
        return 0;
    }
    int leftt=kth(root.left, k, n);
    int rightt=kth(root.right, k, n);
    if(leftt==-1&&rightt==-1)
    {
        return -1;
    }
    int max=Math.max(leftt,rightt);
    if(max+1==k)
    {
        System.out.println(root.data);
    }
    return max+1;
 }   
 public static void main(String args[])
 {
    node root = new node(1);
    root.left = new node(2);
    root.right = new node(3);
    root.left.left = new node(4);
    root.left.right = new node(5);
    root.right.left = new node(6);
    root.right.right = new node(7);
    int k = 1 ;
    System.out.println(kth(root, k,6));
 }
}
