class Solution {
    public int maxProfit(int[] prices) {
        int len = prices.length;
        int[][] dp = new int[len+1][len+1];
        for(int[] arr:dp){
            Arrays.fill(arr, -1);
        }
        return maxProfit(prices, 0, 0, dp);
    }

    private int maxProfit(int[] prices, int ind, int buyingInd, int[][] dp){
        int len = prices.length;
        if(ind > len){
            return 0;
        }
        if(dp[ind][buyingInd]!=-1){
            return dp[ind][buyingInd];
        }
        if(buyingInd == 0){
            return dp[ind][buyingInd]=Math.max(maxProfit(prices, ind+1, 0, dp), maxProfit(prices, ind+1, ind, dp));
        }
        if(prices[ind-1]>prices[buyingInd-1]){
            return dp[ind][buyingInd]=Math.max(prices[ind-1]-prices[buyingInd-1]+maxProfit(prices, ind+2, 0, dp), maxProfit(prices, ind+1, buyingInd, dp));
        }
        return dp[ind][buyingInd]=maxProfit(prices, ind+1, buyingInd, dp);
    }
}

/***
                 0 1 2 3 4
Input: prices = [1,3,4,0,4]

Output: 6


ind, buyingInd

buyingInd != -1 
ind -> Sell at ind/ Not sell at ind

buyingInd == -1 => I do not hold a Neetcoin right now
ind-> Buy at ind/ Not buy at ind

(0,-1) -> (1,-1)
 |
(1,0) -> price[ind]>price[buyingInd] => profit+maxProfit(3,-1)
 |
(2,0)


Math.max(profit+maxProfit(3,-1), maxProfit(2,0))
*/
