//{ Driver Code Starts
import java.util.*;
import java.io.*;
import java.lang.*;

class DriverClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            ArrayList<ArrayList<Integer>> list = new ArrayList<>();
            int V = sc.nextInt();
            int E = sc.nextInt();
            for (int i = 0; i < V; i++)
                list.add(i, new ArrayList<Integer>());
            for (int i = 0; i < E; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                list.get(u).add(v);
            }
            if (new Solution().isCyclic(V, list) == true)
                System.out.println("1");
            else
                System.out.println("0");
        }
    }
}
// } Driver Code Ends


/*Complete the function below*/

class Solution {
    // Function to detect cycle in a directed graph.
    public boolean DFS(int src,ArrayList<ArrayList<Integer>> adj,int[] vis){
        if(vis[src]==0) return true; //0 means in same path 
        if(vis[src]==1) return false; // 1 means visited in different path as it is already visited so return flse
        vis[src]=0 ;// preorder and same path
        for(Integer nbr: adj.get(src)){
            if(DFS(nbr,adj,vis)==true) return true;
        }
        vis[src]=1 ;// post order for different path visited
        return false;
    }
    public boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {
        // code here
        // using kah's algo ..get topo sort and then after this if some unvisited nodes remain cyclic it is
        int[] incoming = new int[V];
        // filling incoming
        for(int i=0;i<V;i++){
            for(Integer nbr : adj.get(i)){
                incoming[nbr]++;
            }
        }
        
        int[] order = new int[V];
        int idx = 0;
        int count=0;
        Queue<Integer> q = new LinkedList<>();
        
        for(int i=0;i<V;i++){
            if(incoming[i]==0){
                q.add(i);
                
            }
        }
        
        while(q.size()>0){
            int front = q.remove();
            order[idx++] = front;
            count++;
            for(Integer nbr : adj.get(front)){
                incoming[nbr]--;
                if(incoming[nbr]==0) q.add(nbr);
            }
        }
        
        if(count==V) return false;
        return true;
        
        // we will use graph coloring approach wher -1 is unvisited,0 is visited in same path and 1 means visited in different path,
        //same path means cyclix
        // int[] vis = new int[V];
        // Arrays.fill(vis,-1);
        // for(int i=0;i<V;i++){
        //     if(DFS(i,adj,vis)==true) return true;
        // }
        // return false;
    }
}