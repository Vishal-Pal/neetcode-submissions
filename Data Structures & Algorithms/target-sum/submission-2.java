class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int len = nums.length;
        int sum = Arrays.stream(nums).sum();
        int[][] memo = new int[len][2*sum+1];
        for(int[] arr:memo){
            Arrays.fill(arr, Integer.MIN_VALUE);
        }
        return ways(nums, target, 0, 0, len, sum, memo);
    }

    private int ways(int[] nums, int target, int ind, int total, int len, int sum, int[][] memo){
        if(ind == len){
            return total == target ? 1:0;
        }
        if(memo[ind][total+sum]!=Integer.MIN_VALUE){
            return memo[ind][total+sum];
        }
        return memo[ind][total+sum] = ways(nums, target, ind+1, total+nums[ind], len, sum, memo)+ways(nums, target, ind+1, total-nums[ind], len, sum, memo);
    }
}