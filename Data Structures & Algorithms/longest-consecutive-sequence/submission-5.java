class Solution {
    public int longestConsecutive(int[] nums) {
        int lcsLen = 0;

        Set<Integer> numSet = new HashSet<>();
        for(int num:nums){
            numSet.add(num);
        }

        for(int num:numSet){
            // Check if num is start of sequence or not
            if(numSet.contains(num-1)){
                continue;
            }
            int len = 1;
            while(numSet.contains(num+len)){
                len++;
            }
            lcsLen = Math.max(lcsLen, len);
        }
        
        return lcsLen; 
    }
}