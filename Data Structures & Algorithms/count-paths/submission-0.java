class Solution {
    public int uniquePaths(int m, int n) {
        int[][] noOfPaths = new int[m][n];
        for(int i=0;i<m;i++){
            noOfPaths[i][n-1]=1;
        }
        for(int j=0;j<n;j++){
            noOfPaths[m-1][j]=1;
        }
        for(int i=m-2;i>=0;i--){
            for(int j=n-2;j>=0;j--){
                noOfPaths[i][j]=noOfPaths[i+1][j]+noOfPaths[i][j+1];
            }
        }
        return noOfPaths[0][0];
    }
}
