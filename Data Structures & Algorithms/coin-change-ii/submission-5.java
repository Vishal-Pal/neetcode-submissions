class Solution {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        int len = coins.length;
        int[] dp = new int[amount+1];
        dp[0]=1;
        for(int j=len-1;j>=0;j--){
            for(int i=1;i<=amount;i++){
                if(i<coins[j]){
                    continue;
                }
                dp[i]+=dp[i-coins[j]];
            }
        }
        
        return dp[amount];
    }
}