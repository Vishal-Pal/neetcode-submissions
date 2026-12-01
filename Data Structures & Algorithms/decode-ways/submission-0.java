class Solution {
    public int numDecodings(String s) {
        int len = s.length();
        int[] dp = new int[len];
        Arrays.fill(dp, -1);
        return numDecodings(s, 0, len, dp);
    }

    private int numDecodings(String s, int ind, int len, int[] dp){
        if(ind>=len){
            return 1;
        }
        if(s.charAt(ind)=='0'){
            return dp[ind]=0;
        }
        if(dp[ind]!=-1){
            return dp[ind];
        }
        if(ind == len-1){
            return 1;
        }
        int res = 0;
        res+=numDecodings(s, ind+1, len, dp);
        int twoDigitVal = Integer.valueOf(s.substring(ind, ind+2));
        if(twoDigitVal<=26){
            res+=numDecodings(s, ind+2, len, dp);
        }
        return dp[ind]=res;
    }
}

/***



sub-> substring

sub starts with 0 -> num of decodings = 0
Leading 0 cannot be mapped

"1012"

"1"

substring of length 1
and substring of length 2

Why not more than 2?

Substrings that can be mapped to letters -> Length 1/ 2
Length 1-> val=0 is not allowed
Length 2-> val>26 is not allowed

numDecodings(s) = numDecodings(s.substring(1))+numDecodings(s.substring(2))?

substring(0,0) and substring(0,1) are valid

"1"
"012"

"2127"

"327" - "3" "27" , "32" "7"

"10"
"12"->"1", "2"/ "12"

s.length == 2
Integer.valueOf(s)<=26 -> 2 ways -> 10/ 20 -> 1 / 2

s.length = 1
s = 0 -> 0/1


"226"

"2","26"
"26"- "26"/"2""6"
"22","6"

*/