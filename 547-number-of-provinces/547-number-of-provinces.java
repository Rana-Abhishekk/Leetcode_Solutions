class Solution {
    public void DFS(int src,int[][] isConnected,boolean[] vis){
        if(vis[src] ==true) return;
        vis[src] = true;
        for(int i=0;i<isConnected.length;i++){
            if(isConnected[src][i]==1)
            DFS(i,isConnected,vis);
        }
    }
     
    public int findCircleNum(int[][] isConnected) {
        // given a matrix list 
//         int n = isConnected.length;
//         int m = isConnected[0].length;
//         ArrayList<Integer>[] adj = new ArrayList[n];
//         for(int i=0;i<n;i++){
//             adj[i] = new ArrayList<>();
//         }
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 if(isConnected[i][j]==1){
                
//                 adj[i].add(isConnected[i][j]);
//                     }
//             }
//         }
        int n = isConnected.length;
        boolean[] vis = new boolean[n];
        int count = 0;
        for(int i=0;i<isConnected.length;i++){
            if(vis[i] == false){
                
                DFS(i,isConnected,vis);
                count++;
            }
        }
        return count;
    }
}