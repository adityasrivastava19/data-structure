import java.lang.reflect.Array;
import java.util.*;
public class bfs {
    static class Edge{
        int src;
        int dest ;
        int wt;
        public Edge(int src,int dest,int wt)
        {
            this.src=src;
            this.dest=dest;
            this.wt=wt;
        }
    }
    public static void create(int edge[][] ,ArrayList<Edge>graph[])
    {
        for(int i=0;i<edge.length;i++)
        {
            graph[i]=new ArrayList<>();
        }
        for(int i=0;i<graph.length;i++)
        {
            int src=edge[i][0];
            int dest=edge[i][1];
            int wt=edge[i][2];
            graph[src].add(new Edge(src,dest,wt)) ;
            graph[dest].add(new Edge(dest,src,wt)) ;   
        }
    }
    public static void bfs(ArrayList<Edge>graph[],int start,boolean vis[])
    {
        Queue<Integer>q=new LinkedList<>();
        q.add(start);//giving the starting point
        while(!q.isEmpty())
        {
            int curr=q.remove();
            if(!vis[curr])
            {
                System.out.print(curr);
                vis[curr]=true;
                for(int i=0;i<graph[curr].size();i++)
                {
                    Edge e=graph[curr].get(i);
                    if (!vis[e.dest]) {
                        q.add(e.dest);
                    }
                }
                System.out.print(" -> ");
            }

        }
        
    }
    public static void main(String args[])
    {
        int[][] edges = {
    {0, 1, 1},
    {0, 2, 1},
    {1, 3, 1},
    {2, 4, 1},
    {3, 4, 1},
    {3, 5, 1},
    {4, 5, 1},
    {5, 6, 1}};
    int v=7;
    ArrayList<Edge>graph[]=new ArrayList[edges.length];
         boolean vis[]=new boolean[edges.length];
    create(edges, graph);
    bfs(graph, 6,vis);
    }
}
