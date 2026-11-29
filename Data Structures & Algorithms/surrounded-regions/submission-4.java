class Solution {
    private int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};
    public void solve(char[][] board) {
        int rows = board.length, cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];
        for(int col=0;col<cols;col++){
            visit(board, 0, col, rows, cols);
            visit(board, rows-1, col, rows, cols);
        }
        for(int row=0;row<rows;row++){
            visit(board, row, 0, rows, cols);
            visit(board, row, cols-1, rows, cols);
        }
        for(int row=0;row<rows;row++){
            for(int col=0;col<cols;col++){
                if(board[row][col]=='O'){
                    board[row][col]='X';
                } else if(board[row][col]=='#'){
                    board[row][col]='O';
                }
            }
        }
    }

    private void visit(char[][] board, int row, int col, int rows, int cols){
        if(row<0||row==rows
        ||col<0||col==cols
        ||board[row][col]!='O'){
            return;
        }
        board[row][col]='#';
        for(int[] direction:directions){
            int nextRow = row+direction[0], nextCol = col+direction[1];
            visit(board, nextRow, nextCol, rows, cols);
        }
    }
}