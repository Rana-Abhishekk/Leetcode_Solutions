//{ Driver Code Starts
import java.util.*;
import java.lang.*;
import java.io.*;

class GFG {
	public static void main (String[] args) {

		Scanner sc=new Scanner(System.in);
		int test=sc.nextInt();
		while(test-- > 0){
		    int p=sc.nextInt();             // Take size of both the strings as input
		    int q=sc.nextInt();
		    
		    String s1=sc.next();            // Take both the string as input
	        String s2=sc.next();
		    
		    Solution obj = new Solution();
		    
		    System.out.println(obj.lcs(p, q, s1, s2));
		}
	}
}
// } Driver Code Ends


class Solution
{
     static int lcsUtil(String s1, String s2,int n,int m,int[][] dp){
        //base case
        //base case
        if(n==0 || m==0) return 0;
      
        if(dp[n][m]!=-1){
            return dp[n][m];
        }
        // recursive
        
        if(s1.charAt(n-1)==s2.charAt(m-1)){
            return dp[n][m]=1 + lcsUtil(s1,s2,n-1,m-1,dp);
        }else{
            
           return dp[n][m] = Math.max( lcsUtil(s1,s2,n-1,m,dp),lcsUtil(s1,s2,n,m-1,dp));
        }
        
    }
        
    
    //Function to find the length of longest common subsequence in two strings.
    static int lcs(int x, int y, String s1, String s2)
    {
        // your code here
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n+1][m+1];
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                dp[i][j] = -1;
            }
        }
        return lcsUtil(s1,s2,n,m,dp);
        
    }
    
}