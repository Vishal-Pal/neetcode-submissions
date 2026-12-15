class Solution {
    public int uniquePaths(int m, int n) {
        int[] noOfPaths = new int[n];
        Arrays.fill(noOfPaths,1);
        for(int i=m-2;i>=0;i--){
            for(int j=n-2;j>=0;j--){
                noOfPaths[j]+=noOfPaths[j+1];
            }
        }
        return noOfPaths[0];
    }
}
