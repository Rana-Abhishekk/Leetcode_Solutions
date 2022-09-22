class Solution {
    class Graph{
       public ArrayList<Integer>[] adj; // an array containing arraylists as its elements
       Graph(int n){
            adj = new ArrayList[n]; // don't need<> 
            for(int i=0;i<n;i++){
                adj[i] = new ArrayList<>();
            }
        }
        public void addEdge(int src,int dest){
            adj[src].add(dest);
            adj[dest].add(src);
        }

        
    }
    public boolean DFS(Graph g , int src , int dest,boolean[] vis){
        if(src==dest) return true;
        if(vis[src] == true) return false;
        vis[src] = true;
        for(Integer nbr : g.adj[src]){
           if( DFS(g,nbr,dest,vis) == true){
               return true;
           }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        // we have to apply dfs for that we also need a grapn h class converting edge list aaray to an adjacency list
        // real question do we need vis yes we need it
        boolean[] vis = new boolean[n];
        Graph g = new Graph(n);
        for(int[] edge : edges){
            g.addEdge(edge[0],edge[1]);
            g.addEdge(edge[1],edge[0]); // bidirectional
        }
       return DFS(g,source,destination,vis);
    }
}