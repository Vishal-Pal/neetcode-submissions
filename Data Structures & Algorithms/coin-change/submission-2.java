class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        Arrays.fill(dp, -2);
        int res = dfs(coins, amount, dp);
        return res == Integer.MAX_VALUE?-1:res;
    }

    private int dfs(int[] coins, int amount, int[] dp){
        if(amount == 0){
            return 0;
        }
        if(dp[amount]!=-2){
            return dp[amount];
        }
        int res = Integer.MAX_VALUE;
        for(int coin:coins){
            if(coin>amount){
                continue;
            }
            int subRes = dfs(coins, amount-coin, dp);
            if(subRes == Integer.MAX_VALUE){
                continue;
            }
            res = Math.min(res, 1+subRes);
        }
        return dp[amount]=res;
    }
}


/***

[10,5,1]
if(amount>coins[ind]){
int coins = amount/coins[ind];

}

[1,5,6,10] , 12
10,1,1 = 3
6,6 = 2

for any coin, if the amount is greater than the coin
Then add 1 to the coins amount

[1,5,6,10]
1,12
1,11
1
Math.min(1+coinChange(target-val), coinChange(target, ind+1))

 0 - 0,11 -- 0,10
 |    |       |
 1,12 1,11    1,10

*/