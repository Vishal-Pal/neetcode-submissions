class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->a[0]==b[0]?Integer.compare(a[1], b[1]):Integer.compare(a[0],b[0]));
        List<int[]> mergedIntervalList = new ArrayList<>();
        mergedIntervalList.add(intervals[0]);
        int ind = 0;
        for(int i=1;i<intervals.length;i++){
            int[] prevInterval = mergedIntervalList.get(ind);
            int[] currInterval = intervals[i];
            if(currInterval[0]>prevInterval[1]){
                mergedIntervalList.add(currInterval);
                ind++;
            } else{
                prevInterval[1] = Math.max(prevInterval[1], currInterval[1]);
                mergedIntervalList.set(ind, prevInterval);
            }
        }
        int[][] res = new int[ind+1][2];
        ind = 0;
        for(int[] interval:mergedIntervalList){
            res[ind++]=interval;
        }
        return res;
    }
}


/***

[[6,7],[1,5],[1,3]]
a[0]=b[0]=> a[1],b[1]

Either the last interval is not overlapping with the current one
Or it will be

[1,3] [1,5] [6,7]

[[1,5]]
ind = 0
i = 2
prevInterval = [1,5]
currInterval = [1,5]
*/