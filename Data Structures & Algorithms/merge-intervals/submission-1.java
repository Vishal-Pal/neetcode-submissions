class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));
        Deque<int[]> mergedStack = new ArrayDeque<>();
        mergedStack.push(intervals[0]);
        for(int i=1;i<intervals.length;i++){
            int[] prevInterval = mergedStack.peek();
            int[] currInterval = intervals[i];
            if(currInterval[0]>prevInterval[1]){
                mergedStack.push(currInterval);
            } else{
                mergedStack.peek()[1] = Math.max(prevInterval[1], currInterval[1]);
            }
        }
        int ind = mergedStack.size()-1;
        int[][] res = new int[ind+1][2];
        while(!mergedStack.isEmpty()){
            res[ind--]=mergedStack.pop();
        }
        return res;
    }
}