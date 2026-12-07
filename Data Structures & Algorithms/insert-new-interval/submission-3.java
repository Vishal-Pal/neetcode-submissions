class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int len = intervals.length;
        int ind = 0;
        Deque<int[]> stack = new ArrayDeque<>();
        boolean isAdded = false;
        while(ind<len){
            int[] interval = intervals[ind];
            if(isOverlap(interval, newInterval)){
                interval[0]=Math.min(interval[0], newInterval[0]);
                interval[1]=Math.max(interval[1], newInterval[1]);
                isAdded = true;
            } else if(interval[0]>newInterval[0]){
                stack.push(newInterval);
                isAdded = true;
            }
            stack.push(interval);
            ind++;
            if(isAdded){
                break;
            }
        }
        while(ind<len && isOverlap(stack.peek(), intervals[ind])){
            int[] interval = stack.pop();
            int[] nextInterval = intervals[ind++];
            interval[0]=Math.min(interval[0], nextInterval[0]);
            interval[1]=Math.max(interval[1], nextInterval[1]);
            stack.push(interval);
        }
        while(ind<len){
            stack.push(intervals[ind++]);
        }
        if(!isAdded){
            stack.push(newInterval);
        }
        len = stack.size();
        int[][] newIntervals = new int[len][2];
        ind = len-1;
        while(ind>=0){
            newIntervals[ind--] = stack.pop();
        }
        return newIntervals;
    }

    private boolean isOverlap(int[] interval1, int[] interval2){
        int start1 = interval1[0], end1 = interval1[1];
        int start2 = interval2[0], end2 = interval2[1];
        return (start1<=start2 && start2<=end1)
        || (start1<=end2 && end2<=end1)
        || (start2<=start1 && start1<=end2)
        || (start2<=end1 && end1<=end2);
    }
}