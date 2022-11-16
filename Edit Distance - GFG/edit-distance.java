//{ Driver Code Starts
import java.util.*;
import java.lang.*;
import java.io.*;
class GFG {
    public static void main(String[] args) throws IOException {
        BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());
        while (T-- > 0) {
            String s1 = br.readLine();
            String[] S = s1.split(" ");
            String s = S[0];
            String t = S[1];
            Solution ob = new Solution();
            int ans = ob.editDistance(s, t);
            System.out.println(ans);
        }
    }
}

// } Driver Code Ends


class Solution {
    public int editDistanceHelper(String s, String t,int n,int m){
        // base case 
        if(n==0) return m;
        if(m==0) return n;
        if(m==0 && n==0) return 0;
        // recursive
        int minim = 0;
        if(s.charAt(n-1)==t.charAt(m-1)){
            return editDistanceHelper(s,t,n-1,m-1);
        }else{
            // there will be three calls for insert,del,replace
            int ins =  editDistanceHelper(s,t,n,m-1);
            int del = editDistanceHelper(s,t,n-1,m);
            int rep =  editDistanceHelper(s,t,n-1,m-1);
            minim = Math.min(ins,Math.min(del,rep)) +1;
        }
        return minim;
    }
    
    // tabulation 
    public int tabulation(String s, String t,int n,int m){
        int[][] dp = new int[n+1][m+1];
        for(int i=0;i<=n;i++) dp[i][0]=i;
        for(int i=0;i<=m;i++) dp[0][i]=i;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s.charAt(i-1)==t.charAt(j-1)){ // diagonal 
                    dp[i][j] = dp[i-1][j-1];
                }else{
                    //min(left,right,diagonal) +1
                    dp[i][j] = Math.min(dp[i-1][j-1],Math.min(dp[i-1][j],dp[i][j-1])) +1;
                }
            }
        }
        return dp[n][m];
    }
    public int editDistance(String s, String t) {
        // Code here
        // 3 recursive calls start from the last if ch is same go to second last if not same apply 3 calls 
       //int res =  editDistanceHelper(s,t,s.length(),t.length());
       int tab = tabulation(s,t,s.length(),t.length());
       return tab;
        
    }
}