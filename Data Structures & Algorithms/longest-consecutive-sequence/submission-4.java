class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for(int num:nums){
            numSet.add(num);
        }
        int lcsLen = 0;
        for(int num:numSet){
            // Check if num is start of sequence or not
            if(numSet.contains(num-1)){
                continue;
            }
            int len = 0;
            while(numSet.contains(num)){
                len++;
                num++;
            }
            lcsLen = Math.max(lcsLen, len);
        }
        return lcsLen; 
    }
}


/***

[2,20,4,10,3,4,5]

[2,3,4,4,5,10,20]

O(nlogn) O(1)/O(n)

3-> It will be start of a sequence/ or it won't be

It won't be start of a sequence?
3-1 = 2

If 2 exists in the array then 3 won't be the start of the longest consecutive sequence

Step 1 - Add all the elements to set to help with existence check in constant time
Step 2 - To skip the elements that are not start of a long strictly increasing sequence
Step 3 - Calculate length of the sequence starting from the remaining number
Step 4 - Update max length if required

*/