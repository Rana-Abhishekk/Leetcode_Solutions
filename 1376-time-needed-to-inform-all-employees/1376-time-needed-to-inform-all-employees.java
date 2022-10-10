class Solution {
   static class pair {
      
      int nbr;
      int wt;

      pair( int nbr, int wt) {
         
         this.nbr = nbr;
         this.wt = wt;
      }
   }
     class graph{
         // unweighted
        ArrayList<pair>[] adj;
        graph(int n){
            adj = new ArrayList[n];
            for(int i=0;i<n;i++){
                adj[i] = new ArrayList<>();
            }
        }
    
    
    public void addEdge( int src , int des , int wt){
        // undirected 
        adj[src].add(new pair(des,wt));
       // adj[des].add(new pair(src,wt));
        
    }
        
    }
    public int DFS(int headID , int totalT , graph g){
        // try DFS and get max
        int maxT = totalT;
        for(pair p : g.adj[headID]){
            maxT = Math.max(maxT,DFS(p.nbr,totalT+p.wt,g));
        }
        return maxT;
    }
    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        graph g = new graph(manager.length);
         int totalT = 0;
        for(int i=0;i<manager.length;i++){
            if(manager[i]==-1){
                totalT = informTime[i];
            }else
            g.addEdge(manager[i],i,informTime[i]);
        }
        
       
        return DFS(headID,totalT,g);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
}