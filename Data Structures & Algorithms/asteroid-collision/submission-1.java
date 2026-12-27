class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();
        for(int asteroid:asteroids){
            boolean isDestroyed = false;
            while(!st.isEmpty() && asteroid<0 && st.peek()>0){
                if(Math.abs(asteroid)<st.peek()){
                    isDestroyed = true;
                    break;
                } else if(Math.abs(asteroid)==st.peek()){
                    isDestroyed = true;
                    st.pop();
                    break;
                }
                st.pop();
            }
            if(isDestroyed){
                continue;
            }
            st.push(asteroid);
        }
        int len = st.size();
        int[] res = new int[len];
        int ind = len-1;
        while(!st.isEmpty()){
            res[ind--]=st.pop();
        }
        return res;
    }
}

/***

[2,4,-8,-1]



[2,4]
*/