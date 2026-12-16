class Solution {
    int count=0;
    public int uniquePathsIII(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int left=0;
        int right=0;
        int empty=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    left=i;
                    right=j;
                }
                if(grid[i][j]!=-1){
                    empty++;
                }
            }
        }
        dfs(grid, left,right,empty);
        return count;
    }
    void dfs(int[][] grid, int i, int j, int empty){
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length || grid[i][j]==-1){
            return;
        }
        if(grid[i][j]==2){
            if(empty==1){
                count++;
            }
            return;
        }
        int temp = grid[i][j];
        grid[i][j]=-1;
        dfs(grid, i+1, j, empty-1);
        dfs(grid, i-1, j, empty-1);
        dfs(grid, i, j+1, empty-1);
        dfs(grid, i, j-1, empty-1);
        grid[i][j]=temp;
    }
}