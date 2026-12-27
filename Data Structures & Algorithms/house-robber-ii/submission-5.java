class Solution {
    public int rob(int[] nums) {
        int len = nums.length;
        if(len == 1){
            return nums[0];
        }
        int[] dp = new int[len];
        Arrays.fill(dp, -1);
        int robFromFirst = rob(nums, 0, len-2, dp);
        Arrays.fill(dp, -1);
        return Math.max(robFromFirst, rob(nums, 1, len-1, dp));
    }

    private int rob(int[] nums, int ind, int end, int[] dp){
        if(ind>end){
            return 0;
        }
        if(dp[ind]!=-1){
            return dp[ind];
        }
        return dp[ind] = Math.max(nums[ind]+rob(nums, ind+2, end, dp), rob(nums, ind+1, end, dp));
    }
}