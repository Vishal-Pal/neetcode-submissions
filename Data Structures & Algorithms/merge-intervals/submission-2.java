class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));
        List<int[]> mergedList = new ArrayList<>();
        mergedList.add(intervals[0]);
        for(int i=1;i<intervals.length;i++){
            int[] prevInterval = mergedList.get(mergedList.size()-1);
            int[] currInterval = intervals[i];
            if(currInterval[0]>prevInterval[1]){
                mergedList.add(currInterval);
            } else{
                mergedList.get(mergedList.size()-1)[1] = Math.max(prevInterval[1], currInterval[1]);
            }
        }
        return mergedList.toArray(new int[mergedList.size()][]);
    }
}