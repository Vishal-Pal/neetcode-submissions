class Solution {
    public String longestCommonPrefix(String[] strs) {
        int len = strs.length;
        if(len == 1){
            return strs[0];
        }
        String prefix = strs[0];
        for(int i=1;i<len;i++){
            String str = strs[i];
            int ind = 0, end = Math.min(prefix.length(), str.length());
            while(ind<end){
                if(prefix.charAt(ind)!=str.charAt(ind)){
                    break;
                }
                ind++;
            }
            prefix = prefix.substring(0,ind);
            if(prefix.isEmpty()){
                break;
            }
        }
        return prefix;
    }
}

/***
["bat","bag","bank","band"]
        ^
prefix = "bat"

"bag" "bat" 

prefix = "ba"

"bank" "ban"

*/