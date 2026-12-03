class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        for(int curr=1;curr<=amount;curr++){
            dp[curr]=Integer.MAX_VALUE;
            for(int coin:coins){
                if(coin>curr || dp[curr-coin]==Integer.MAX_VALUE){
                    continue;
                }
                dp[curr] = Math.min(dp[curr], 1+dp[curr-coin]);
            }
        }
        return dp[amount] == Integer.MAX_VALUE?-1:dp[amount];
    }
}