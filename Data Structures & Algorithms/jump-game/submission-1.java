class Solution {
    public boolean canJump(int[] nums) {
        int len = nums.length;
        boolean[] dp = new boolean[len];
        dp[len-1] = true; // Can always reach the last index from the last index
        for(int ind=len-2;ind>=0;ind--){
            for(int dist=nums[ind];dist>=1;dist--){
                int jumpInd = dist+ind;
                if(jumpInd>len-1 || dp[jumpInd]){
                    dp[ind] = true;
                    break;
                }
            }
        }
        return dp[0];
    }
}