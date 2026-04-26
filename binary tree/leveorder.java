import java.util.*;
public class leveorder {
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
      
           public static void level(node root)
           {
            if(root ==null)
            {
                return;
            }
            Queue<node> q=new LinkedList<>();
            q.add(root);
            q.add(null);
            while(!q.isEmpty())
            {
                node curr=q.remove();
                if(curr==null)
                {
                    System.out.println();
                    if(q.isEmpty())
                    {
                        break;
                    }
                    else{
                        q.add(null);
                    }
                }
                else{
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
       }
         public static void main(String[] args) {
              int arr[]={1,2,3,-1,-1,4,5,-1,-1,-1,6,-1,-1};
              binaytree b=new binaytree();
              node root=b.buildtree(arr);
              b.level(root);
            
              
         }
   } 
 
   
