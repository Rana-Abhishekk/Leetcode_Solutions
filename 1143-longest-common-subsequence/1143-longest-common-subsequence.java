class Solution {
    public int lcs(String s1, String s2,int n,int m,int[][] dp){
        //base case
        if(n==0 || m==0) return 0;
      
        if(dp[n][m]!=-1){
            return dp[n][m];
        }
        // recursive
        
        if(s1.charAt(n-1)==s2.charAt(m-1)){
            return dp[n][m]=1 + lcs(s1,s2,n-1,m-1,dp);
        }else{
            
           return dp[n][m] = Math.max( lcs(s1,s2,n-1,m,dp),lcs(s1,s2,n,m-1,dp));
        }
        
    }
    
    // tabulation 
    public int tab(String s1, String s2,int n,int m,int[][] dp){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    // diagonal+1
                    dp[i][j]=dp[i-1][j-1]+1;
                }else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[n][m];
}
    public int longestCommonSubsequence(String s1, String s2) {
        // we will take last index of both the strings --> if boh are equal we will go (n-1) idx and add 1 to solution
        // recursively check for the left out string if last indices aren't equal it will go both ways
        // if string is empty return 0
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n+1][m+1];
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                dp[i][j] = -1;
            }
        }
        //int ans =  lcs(s1,s2,n,m,dp);
        int ans = tab(s1,s2,n,m,dp);
        return ans;
    }
}