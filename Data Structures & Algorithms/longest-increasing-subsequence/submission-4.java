class Solution {
    public int lengthOfLIS(int[] nums) {
        int len = nums.length;
        int maxLen = 0;
        int[] lisLength = new int[len];
        for(int ind1=0;ind1<len;ind1++){
            lisLength[ind1] = 1;
            int num1 = nums[ind1];
            for(int ind2=0;ind2<ind1;ind2++){
                if(nums[ind2]>=num1){
                    continue;
                }
                lisLength[ind1] = Math.max(lisLength[ind1],1+lisLength[ind2]);
            }
            maxLen = Math.max(maxLen, lisLength[ind1]);
        }
        return maxLen;
    }
}