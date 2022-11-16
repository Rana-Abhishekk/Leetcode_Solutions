class Solution {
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
    public int minDistance(String word1, String word2) {
         int tab = tabulation(word1,word2,word1.length(),word2.length());
       return tab;
    }
}