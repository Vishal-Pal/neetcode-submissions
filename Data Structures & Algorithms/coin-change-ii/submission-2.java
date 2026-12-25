class Solution {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        int[][] dp = new int[amount+1][coins.length];
        for(int[] arr:dp){
            Arrays.fill(arr, -1);
        }
        return dfs(coins, amount, 0, dp);
    }

    private int dfs(int[] coins, int amount, int ind, int[][] dp){
        if(amount == 0){
            return 1;
        }
        if(amount<0 || ind >= coins.length || amount<coins[ind]){
            return 0;
        }
        if(dp[amount][ind]!=-1){
            return dp[amount][ind];
        }
        return dp[amount][ind] = dfs(coins, amount, ind+1, dp) + dfs(coins, amount-coins[ind], ind, dp);
    }
}


/***

[1,2,3]

[1,1,1,1]
[1,1,2]
[2,1,1]
[1,3]
[3,1]
[2,2]


ways(4)
tw = 0

nWays = ways(3)
nWays = ways(2)
nWays = ways(1)
nWays = ways(0)


**/