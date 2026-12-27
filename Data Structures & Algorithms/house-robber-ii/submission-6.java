class Solution {
    public int rob(int[] nums) {
        int len = nums.length;
        if(len == 1){
            return nums[0];
        }
        return Math.max(rob(nums, 0, len-2, len), rob(nums, 1, len-1, len));
    }

    private int rob(int[] nums, int start, int end, int len){
        int[] dp = new int[len+2];
        for(int ind=end;ind>=start;ind--){
            dp[ind] = Math.max(nums[ind]+dp[ind+2], dp[ind+1]);
        }
        return dp[start];
    }
}