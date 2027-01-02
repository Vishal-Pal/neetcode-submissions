class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        if(s3.length()!=s1.length()+s2.length()){
            return false;
        }
        Boolean[][] memo = new Boolean[s1.length()+1][s2.length()+1];
        return isInterleave(s1, s2, s3, 0, 0, memo);
    }


    public boolean isInterleave(String s1, String s2, String s3, int i, int j, Boolean[][] memo) {
        if(i+j == s3.length()){
            return i == s1.length() && j == s2.length();
        }
        if(memo[i][j]!=null){
            return memo[i][j];
        }
        boolean s1Match = i<s1.length() && s1.charAt(i) == s3.charAt(i+j);
        boolean s2Match = j<s2.length() && s2.charAt(j) == s3.charAt(i+j);
        if(s1Match && s2Match){
            return memo[i][j] = isInterleave(s1, s2, s3, i+1, j, memo) || isInterleave(s1, s2, s3, i, j+1, memo);
        } else if(s1Match){
            return memo[i][j] = isInterleave(s1, s2, s3, i+1, j, memo);
        } else if(s2Match){
            return memo[i][j] = isInterleave(s1, s2, s3, i, j+1, memo);
        }
        return memo[i][j] = false;
    }
}