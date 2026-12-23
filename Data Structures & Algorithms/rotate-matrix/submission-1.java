class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        transpose(matrix, n);
        reverseRows(matrix, n);
    }

    private void transpose(int[][] matrix, int n){
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp  = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    private void reverseRows(int[][] matrix, int n){
        for(int i=0;i<n;i++){
            int start = 0, end = n-1;
            while(start<end){
                int temp  = matrix[i][start];
                matrix[i][start] = matrix[i][end];
                matrix[i][end] = temp;
                start++;
                end--;
            }
        }
    }
}
