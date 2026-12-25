class Solution {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        int len = coins.length;
        int[] dp = new int[amount+1];
        dp[0]=1;
        
        for(int j=len-1;j>=0;j--){
            int[] nextDP = new int[amount+1];
            nextDP[0] = 1;
            for(int i=1;i<=amount;i++){
                nextDP[i]=dp[i];
                if(i<coins[j]){
                    continue;
                }
                nextDP[i]+=nextDP[i-coins[j]];
            }
            dp = nextDP;
        }
        
        return dp[amount];
    }
}