class Solution {
    public int maxProfit(int[] prices) {
        int len = prices.length;
        int[][] dp = new int[len+2][2];
        for(int i=len-1;i>=0;i--){
            dp[i][0] = Math.max(prices[i]+dp[i+2][1], dp[i+1][0]);
            dp[i][1] = Math.max(dp[i+1][1], dp[i+1][0]-prices[i]);
        }
        return dp[0][1];
    }
}

/***
                 0 1 2 3 4
Input: prices = [1,3,4,0,4]

Output: 6


i, j

j != -1 
i -> Sell at i/ Not sell at i

j == -1 => I do not hold a Neetcoin right now
i-> Buy at i/ Not buy at i

(0,-1) -> (1,-1)
 |
(1,0) -> price[i]>price[j] => profit+maxProfit(3,-1)
 |
(2,0)


Math.max(profit+maxProfit(3,-1), maxProfit(2,0))

   0 1 2 3 4
   1 3 4 0 4


   0 1 2 3 4 5 6
   0     0 4 0 0
   1     4 0 0 0
   



*/
