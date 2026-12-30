class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int len = nums.length;
        Map<Pair<Integer, Integer>, Integer> memo = new HashMap<>();
        return ways(nums, target, 0, len, memo);
    }

    private int ways(int[] nums, int target, int ind, int len, Map<Pair<Integer, Integer>, Integer> memo){
        if(ind == len){
            return target == 0 ? 1:0;
        }
        Pair<Integer, Integer> pair = new Pair(target, ind);
        if(!memo.containsKey(pair)){
            memo.put(pair, ways(nums, target-nums[ind], ind+1, len, memo)+ways(nums, target+nums[ind], ind+1, len, memo));
        }        
        return memo.get(pair);
    }
}