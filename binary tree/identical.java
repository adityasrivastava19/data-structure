
public class identical {
 static class node
 {
    int data;
    node left;
    node right ;
    node(int data)
    {
        this.data=data;
        left=null;
        right=null;
    }
 } 
 public static boolean isi(node root,node sroot)
 {
    if(root==null && sroot==null)
    {
        return true;
    }
    if(root==null || sroot==null || root.data!=sroot.data)
    {
        return false;
    }
    if(!isi(root.left, sroot.left))
    {
        return false;
    }
    if(!isi(root.right, sroot.right))
    {
        return false;
    }
    return true;
 }  
  public static boolean issub(node root ,node sroot)
  {
    if(root==null)
    {
        return true;
    }
 if(root.data==sroot.data)
 {
    if(isi(root,sroot))
    {
        return true;
    }
 }
 return issub(root.left, sroot)||issub(root.right, sroot);
  }
  public static void main(String args[])
  {
    node root=new node(1);
    root.left=new node(2);
    root.right=new node(3);
    root.left.left=new node(4);
    root.left.right=new node(5);
    node sroot=new node(2);
    sroot.left=new node(4);
    sroot.right=new node(5);
    System.out.println(issub(root, sroot));
  }
}
