class Solution {
    public int maxProduct(int[] nums) {
        int len = nums.length;
        if(len == 1){
            return nums[0];
        }
        int res = nums[0];
        int prevMax = nums[0], prevMin = nums[0];
        for(int ind=1;ind<len;ind++){
            int num = nums[ind];
            int productWithMax = prevMax*num;
            int productWithMin = prevMin*num;
            prevMax = Math.max(num, Math.max(productWithMax, productWithMin));
            prevMin = Math.min(num, Math.min(productWithMax, productWithMin));
            res = Math.max(res, prevMax);
        }
        return res;
    }
}

/***

Brute Force
For each subarray calculate its product
Keep a global maximum, update it when the current subarray product is greater than it
Return the global maximum

TC - O(n^3), SC - O(1)

 2 8 -3 5 
[2,4,-3,5]

[2,4,-3,5]
 ^
      ^  
 product = 2
 product = 8
 product = -24
 product = -120

Maximum Product of all subarrays ending at this index?

Either take current number or skip it

Either to continue the existing product or start a new subarray from the current index

Deciding factor will be which one is larger

maxProductAtIndex[i]=Math.max(maxProductAtIndex[i-1]*nums[i],nums[i]);

nums = 

 -3 0  0
[-3,0,-2]

Brute Force - O(n^3)=> Optimized Brute Force - O(n^2)

4*10^8

maxIncludingThisNumber - -24
this number  -3

        -3*5=-15,-24*5=-120, 5=> prevMax = 5, prevMin = -120 -1, -5, 120
[2,4,-3,5,-1]

currNum
prevMax
prevMin
*/