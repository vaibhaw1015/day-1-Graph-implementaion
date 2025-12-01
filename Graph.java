import java.util.*;
public class Graph {
   static class Edge{
      int src;
      int dest;
      int wt;
      public Edge(int s,int d,int w){
        this.src=s;
        this.dest=d;
        this.wt=w;
      }
      public static void main(String args[]){






        int v=5;
      //  int arr[]=new int [v];
      ArrayList<Edge> graph[]=new ArrayList[v];//type is my arraylist
       for(int i=0; i<v; i++){
         graph[i]=new ArrayList<>();
       }
       //0
       graph[0].add(new Edge(0,1,5));
        //1
        graph[1].add(new Edge(1,0,5));
        graph[1].add(new Edge(1,2,1));
        graph[1].add(new Edge(1,3,3));
        for(int i=0; i<graph[0].size(); i++){
            Edge e=graph[i].get(i);
            System.out.println(e.dest);
        }

      }
   }
    
}
