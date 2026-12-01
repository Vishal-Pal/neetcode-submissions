class Solution {
    public int numDecodings(String s) {
        int len = s.length();
        int curr = 0, next = 1, nextOfNext = 0;
        for(int ind=len-1;ind>=0;ind--){
            if(s.charAt(ind)=='0'){
                curr=0;
            } else{
                curr=next;
                if(ind<len-1 && (s.charAt(ind)=='1'|| s.charAt(ind)=='2' && s.charAt(ind+1)<'7')){
                    curr+=nextOfNext;
                }
            }
            nextOfNext = next;
            next = curr;
            curr = 0;
        }
        return next;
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