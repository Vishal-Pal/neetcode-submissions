class Solution {
    public boolean canJump(int[] nums) {
        int len = nums.length;
        int goal = len-1;
        for(int ind=len-2;ind>=0;ind--){
            if(ind+nums[ind]>=goal){
                goal=ind;
            }
        }
        return goal==0;
    }
}

/***


nums = [1,2,0,1,0]

goal = 4->3->1
ind+nums[ind]>=goal



**/