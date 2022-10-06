class Solution {
    public int numEnclaves(int[][] grid) {
        if(grid==null||grid.length==0)
        {
            return 0;
        }
        int count=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(i*j==0||i==grid.length-1||j==grid[0].length-1)
                {
                    dfs(grid,i,j);
                }
            }
        }
         for(int i=1;i<grid.length-1;i++)
         {
             for(int j=1;j<grid[0].length-1;j++)
             {
                 if(grid[i][j]==1)
                 {
                     count++;
                 }
             }
         }
        return count;
    }
    public void dfs(int[][] grid, int r, int c)
    {
        if(r<0||c<0||r>=grid.length||c>=grid[0].length||grid[r][c]==0)
        {
            return;
        }
        grid[r][c]=0;
        dfs(grid,r-1,c);dfs(grid,r+1,c);dfs(grid,r,c-1);dfs(grid,r,c+1);
    }
}