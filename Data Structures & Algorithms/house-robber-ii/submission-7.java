class Solution {
    public int rob(int[] nums) {
        int len = nums.length;
        if(len == 1){
            return nums[0];
        }
        return Math.max(rob(nums, 0, len-2, len), rob(nums, 1, len-1, len));
    }

    private int rob(int[] nums, int start, int end, int len){
        int curr = 0, next = 0, nextToNext = 0;
        for(int ind=end;ind>=start;ind--){
            curr = Math.max(nums[ind]+nextToNext, next);
            nextToNext = next;
            next = curr;
        }
        return curr;
    }
}