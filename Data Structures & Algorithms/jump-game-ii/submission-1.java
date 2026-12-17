class Solution {
    public int jump(int[] nums) {
        int len = nums.length;
        int jumps = 0, start = 0, end = 0;
        while(end<len-1){
            jumps++;
            int farthest = 0;
            for(int ind=start;ind<=end;ind++){
                farthest = Math.max(farthest, ind+nums[ind]);
            }
            start = end+1;
            end = farthest;
        }
        return jumps;
    }
}
