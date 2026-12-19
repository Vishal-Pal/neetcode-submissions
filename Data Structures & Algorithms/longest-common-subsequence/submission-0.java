class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length()][text2.length()];
        for(int[] arr:dp){
            Arrays.fill(arr, -1);
        }
        return lcs(text1, text2, 0, 0, dp);
    }

    private int lcs(String text1, String text2, int ind1, int ind2, int[][] dp){
        int len1 = text1.length(), len2 = text2.length();
        if(ind1>=len1 || ind2 >= len2){
            return 0;
        }
        if(dp[ind1][ind2]!=-1){
            return dp[ind1][ind2];
        }
        if(text1.charAt(ind1)==text2.charAt(ind2)){
            return dp[ind1][ind2] = 1+lcs(text1, text2, ind1+1, ind2+1, dp);
        }
        return dp[ind1][ind2] = Math.max(lcs(text1, text2, ind1+1, ind2, dp), lcs(text1, text2, ind1, ind2+1, dp));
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

1+(1,1)
(1,1)->2

-> (1,2)->2, (2,1) -> 1

2,2 ->1 / 3,1->0

2,2 -> 3,2 -> 0 2,3 -> 1

2,3 -> 3,3 -> 0 2,4 -> 1


(1,2) -> 1+(2,3)->1 = 2

*/