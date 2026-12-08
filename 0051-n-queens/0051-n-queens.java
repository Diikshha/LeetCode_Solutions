class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        boolean[] leftRow=new boolean[n];
        boolean[] lower = new boolean[2*n-1];
        boolean[] upper = new boolean[2*n-1];
        solve(0,board, ans, leftRow, lower, upper, n);
        return ans;
    }
    private void solve(int col, char[][] board, List<List<String>> ans, boolean[] leftRow, boolean[] lower, boolean[] upper, int n){
        if(col==n){
            List<String> temp = new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }
        for(int row=0;row<n;row++){
            if(!leftRow[row] && !lower[row+col]&& !upper[n-1+col-row]){
                board[row][col]='Q';
                leftRow[row]=true;
                lower[row+col]=true;
                upper[n-1+col-row]=true;
                solve(col+1, board, ans, leftRow, lower, upper, n);
                board[row][col]='.';
                leftRow[row]=false;
                lower[row+col]=false;
                upper[n-1+col-row]=false;
            }
        }
    }
}