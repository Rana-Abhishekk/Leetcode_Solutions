class Solution {
      class graph{
         // unweighted
       public ArrayList<Integer>[] adj;
        graph(int n){
            adj = new ArrayList[n];
            for(int i=0;i<n;i++){
                adj[i] = new ArrayList<>();
            }
        }
    
    
    public void addEdge( int src , int des){
        // undirected 
        adj[src].add(des);
        adj[des].add(src);
        
    }
        
}
    
    public void DFS(int sr , int sc , char[][] grid , boolean[][] vis){
        // negative base case
        if(sr>=grid.length || sc>=grid[0].length || sr<0 || sc<0){
            return;
        }
        if(vis[sr][sc] == true || grid[sr][sc] == '0') return;
        vis[sr][sc] = true;
        
        // 4 direction to go
        DFS(sr+1,sc,grid,vis);
        DFS(sr,sc+1,grid,vis);
        DFS(sr-1,sc,grid,vis);
        DFS(sr,sc-1,grid,vis);
    }
   

    public int numIslands(char[][] grid) {
        // its like get no . of components
        int count = 0;
        // edge list to adj list
        boolean[][] vis = new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(vis[i][j]==false && grid[i][j] != '0'){
                    DFS(i,j,grid,vis);
                    count++;
                }
            }
            
        }
        return count;
}
}