import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class dfs {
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
        for(int i=0;i<graph.length;i++)
        {
            graph[i]=new ArrayList<>();
        }
        for(int i=0;i<edge.length;i++)
        {
            int src=edge[i][0];
            int dest=edge[i][1];
            int wt=edge[i][2];
            graph[src].add(new Edge(src,dest,wt)) ;
            graph[dest].add(new Edge(dest,src,wt)) ;   
        }
    }
    public static void dfs(ArrayList<Edge>graph[],int start,boolean vis[])
    {
        System.out.print(start+" ");
        vis[start]=true;
        for (int i=0;i<graph[start].size();i++)
        {
            Edge e=graph[start].get(i);
            if(!vis[e.dest])
            {
                dfs(graph,e.dest,vis);
            }
        }
    }
    public static boolean haspath(ArrayList<Edge>graph[],int src,int dest,boolean vis[])
    {
        if(src==dest)
        {
            return true;
        }
        vis[src]=true;
        for(int i=0;i<graph[src].size();i++)
        {
            Edge e=graph[src].get(i);
            if(!vis[e.dest] && haspath(graph, e.dest, dest, vis))
            {
                return true;
            }
        }
        return false;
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
    ArrayList<Edge>graph[]=new ArrayList[v];
    create(edges, graph);
    boolean vis[]=new boolean[v];
    dfs(graph, 0, vis);
    vis = new boolean[v];
    System.out.println(haspath(graph, 0, 5, vis));
    }
}
