class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Boolean[] dp = new Boolean[s.length()];
        return wordBreak(s, wordDict, 0, dp);
    }


    private boolean wordBreak(String s, List<String> wordDict, int start, Boolean[] dp) {
        int len = s.length();
        if(start == len){
            return true;
        }
        if(dp[start]!=null){
            return dp[start];
        }
        for(String word:wordDict){
            int end = start+word.length();
            if(end>len){
                continue;
            }
            boolean isMatching = true;
            for(int ind=start;ind<end;ind++){
                if(s.charAt(ind)!=word.charAt(ind-start)){
                    isMatching = false;
                    break;
                }
            }
            if(isMatching && wordBreak(s, wordDict, end, dp)){
                return dp[start] = true;
            }
        }
        return dp[start] = false;
    }
}