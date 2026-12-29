/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        // Sort the intervals
        Collections.sort(intervals, (a,b)->Integer.compare(a.start, b.start));
        // Compare them one by one for conflict
        for(int i=1;i<intervals.size();i++){
            Interval prevInterval = intervals.get(i-1);
            Interval currInterval = intervals.get(i);
            if(prevInterval.end > currInterval.start){
                return false;
            }
        }
        // If no conflict
        return true;
    }
}
