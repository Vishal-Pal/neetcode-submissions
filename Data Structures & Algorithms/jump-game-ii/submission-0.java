class Solution {
    public int jump(int[] nums) {
        int len = nums.length;
        int[] jumps = new int[len];
        Arrays.fill(jumps, Integer.MAX_VALUE);
        jumps[0] = 0;
        for(int ind=0;ind<len-1;ind++){
            for(int dist=1;dist<=nums[ind]&&ind+dist<len;dist++){
                jumps[ind+dist] = Math.min(jumps[ind+dist], 1+jumps[ind]);
            }
        }
        return jumps[len-1];
    }
}

/***
         0 1 2 3 4 5
nums =  [2,4,1,1,1,1]
jumps = [0,1,1,2,2,2]

jumps[i]-> Minimum number of jumps to reach ith index from 0th index

jumps[len-1]




*/
