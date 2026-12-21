class Solution {
    public int maxProfit(int[] prices) {
        int len = prices.length;
        int currBuy = 0, currSell = 0, nextBuy = 0, nextSell = 0, nextToNextBuy = 0;
        for(int i=len-1;i>=0;i--){
            currSell = Math.max(prices[i]+nextToNextBuy, nextSell);
            currBuy = Math.max(nextBuy, nextSell - prices[i]);
            nextToNextBuy = nextBuy;
            nextBuy = currBuy;
            nextSell = currSell;
        }
        return currBuy;
    }
}
