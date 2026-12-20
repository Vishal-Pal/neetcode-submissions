class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];
        for(int ind=0;ind<first.length();ind++){
            for(String str:strs){
                if(ind == str.length() || str.charAt(ind) != first.charAt(ind)){
                    return str.substring(0, ind);
                }
            }
        }
        return first;
    }
}