class Solution {
    public int maxSubArray(int[] nums) {
        int maxSoFar = Integer.MIN_VALUE;
        int maxTillIndex = 0;
        for(int ind=0;ind<nums.length;ind++){
            maxTillIndex = Math.max(maxTillIndex+nums[ind], nums[ind]);
            maxSoFar = Math.max(maxSoFar, maxTillIndex);
        }
        return maxSoFar;
    }
}
