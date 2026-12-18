class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int erase = 0;
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));
        int[] prevInterval = intervals[0];
        int len = intervals.length;
        for(int i=1;i<len;i++){
            int[] currInterval = intervals[i];
            if(prevInterval[1]>currInterval[0]){
                erase++;
                if(prevInterval[1]>currInterval[1]){
                    prevInterval = currInterval;
                }
            } else{
                prevInterval = currInterval;
            }
        }
        return erase;
    }
}


/***


intervals = [[1,2],[2,4],[1,4]]

sort =
intervals = [[1,2],[1,4],[2,4]]
erase++
and skip this
Otherwise if there is no overlap then I'll update my previousInterval to the currentInterval


[[1,4],[2,4],[1,2]]
[[1,4],[1,2],[2,4]]

What I think -> If multiple intervals are overlapping then it is better to keep the interval with a lower end value

[[1,9][2,4][4,6]]

Can I say that the interval that is bigger is better to be erased -> Has more range



[[1,9][1,4][4,6]]

[[1,9],[2,4],[4,6]]

[[1,9],[2,12],[10,13]]

[[1,9],[2,9],[10,12]]

For 2 overlapping intervals -> If the end_j>end_i => Delete j, Otherwise delete i

When to delete?
When end_i>start_j


[[1,4],[5,9],[4,6]]
*/
