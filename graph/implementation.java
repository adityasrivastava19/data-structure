import java.util.*;
public class implementation {
    static class Edge{
        int src;
        int des;
        int wt;
        public Edge(int src,int des,int wt)
        {
            this.src=src;
            this.des=des;
            this.wt=wt;
        }
    }
    public static void main(String args[])
    {
        ArrayList<Edge>graph[]=new ArrayList[5];
        int[][] edges = {
    {0, 1, 5},
    {1, 2, 1},
    {2, 3, 1},
    {1, 3, 3},
    {2, 4, 2}};
     for (int i = 0; i < 5; i++) {
            graph[i] = new ArrayList<>();
        }
            for(int i=0;i<5;i++)
            {
                int src=edges[i][0];
                int des=edges[i][1];
                int wt=edges[i][2];
                graph[src].add(new Edge(src,des,wt));
                graph[des].add(new Edge(des,src,wt));
                System.out.println("edge added");
            }
            for (int i = 0; i < 5; i++) {
            System.out.print(i + " -> ");
            for (Edge e : graph[i]) {
                System.out.print("(" + e.des + "," + e.wt + ") ");
            }
            System.out.println();

    }
}
}