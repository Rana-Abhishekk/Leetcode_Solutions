class Solution {
    class Graph{
        public ArrayList<Integer>[] adj;
        Graph(int n){
            adj = new ArrayList[n];
            for(int i=0;i<n;i++){
                adj[i] = new ArrayList<>();
            }
        }
        public void addEdge(int src,int dest){
            adj[src].add(dest);
             adj[dest].add(src);
        }
    }
    public void DFS(int src , Graph g , boolean[] vis,ArrayList<Integer> comp){
        if(vis[src]==true) return;
        vis[src]= true;
        comp.add(src);
        for(Integer nbr : g.adj[src]){
            DFS(nbr,g,vis,comp);
        }
    }
    
    public long countPairs(int n, int[][] edges) {
        // edge list to adj list
        Graph g = new Graph(n);
        for(int[] edge : edges){
            g.addEdge(edge[0],edge[1]);
        }
        boolean[] vis = new boolean[n];
        long pairC = 0;
        
        for(int i=0;i<n;i++){
            if(vis[i]==false){
                 ArrayList<Integer> comp = new ArrayList<>();
                DFS(i,g,vis,comp);
                int m = comp.size();
                pairC += (m) * (n*1l-m);
            }
        }
        return pairC/2l;
        
    }
}