class Solution {
    public boolean canJump(int[] nums) {
        Boolean[] dp = new Boolean[nums.length];
        return canJump(nums, 0, dp);
    }

    private boolean canJump(int[] nums, int i, Boolean[] dp){
        if(i>=nums.length-1){
            return true;
        }
        if(dp[i]!=null){
            return dp[i];
        }
        for(int dist=nums[i];dist>=1;dist--){
            if(canJump(nums, i+dist, dp)){
                return dp[i]=true;
            }
        }
        return dp[i]=false;
    }
}

/***

Input: 
        0 1 2 3 4
nums = [1,2,0,1,0]
                ^

i -> i>=nums.length-1 - I can jump
nums[i] = some positive value other than zero
or 0
nums[i] = 0
i!=nums.length-1 -> I cannot jump to the last index

nums[i] = 2

dist=1 till nums[i]
1..2...3
canJump(nums, i+dist);

dist = nums[i] -> 1


nums = [1,2,1,0,1]

0->1
1->2
1->3 nums[3] = 0
1->2->3 nums[3] = 0

        0 1 2 3 4 5 6
nums = [1,2,1,1,1,0,4]

1->3->4->5 nums[5]=0 we can't reach the end
1->2->3->4->5 nums[5]=0


*/