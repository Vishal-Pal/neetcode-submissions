class Solution {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        int len = coins.length;
        int[][] dp = new int[amount+1][len+1];
        for(int j=0;j<=len;j++){
            dp[0][j]=1;
        }
        for(int i=1;i<=amount;i++){
            for(int j=len-1;j>=0;j--){
                if(i<coins[j]){
                    continue;
                }
                dp[i][j]=dp[i][j+1]+dp[i-coins[j]][j];
            }
        }
        return dp[amount][0];
    }
}