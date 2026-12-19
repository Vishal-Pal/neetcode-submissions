class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int len1 = text1.length(), len2 = text2.length();
        int[][] dp = new int[len1+1][len2+1];
        for(int ind1=len1-1;ind1>=0;ind1--){
            for(int ind2=len2-1;ind2>=0;ind2--){
                if(text1.charAt(ind1)==text2.charAt(ind2)){
                    dp[ind1][ind2]=1+dp[ind1+1][ind2+1];
                    continue;
                }
                dp[ind1][ind2]=Math.max(dp[ind1+1][ind2],dp[ind1][ind2+1]);
            }
        }
        return dp[0][0];
    }
}


/***

ind1, ind2
         01234
text1 = "cat", 
          ^
text2 = "crabt" 
             ^

ind1>=len1 || ind2>=len2 => return 0



len1 = 3, len2 = 5 4,6


0 1 2 3
1 0 0 0
2 0 0 0
3 0 0 0
4 0 1 0
5 0 0 0

1+(1,1)
(1,1)->2

-> (1,2)->2, (2,1) -> 1

2,2 ->1 / 3,1->0

2,2 -> 3,2 -> 0 2,3 -> 1

2,3 -> 3,3 -> 0 2,4 -> 1


(1,2) -> 1+(2,3)->1 = 2

*/