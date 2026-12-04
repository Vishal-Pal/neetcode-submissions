class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> courseMap = new HashMap<>();
        int[] indegree = new int[numCourses];
        for(int[] prerequisite:prerequisites){
            int course = prerequisite[0];
            int prerequisiteCourse = prerequisite[1];
            indegree[course]++;
            courseMap.computeIfAbsent(prerequisiteCourse, k->new ArrayList<>()).add(course);
        }
        Set<Integer> courseSet = new LinkedHashSet<>();
        Queue<Integer> q = new ArrayDeque<>();
        for(int course=0;course<numCourses;course++){
            if(indegree[course]==0){
                q.offer(course);
            }
        }
        int[] res = new int[numCourses];
        int finished = 0;
        while(!q.isEmpty()){
            int course = q.poll();
            res[finished++]=course;
            List<Integer> adjCourses = courseMap.get(course);
            if(adjCourses==null){
                continue;
            }
            for(int adjCourse:adjCourses){
                indegree[adjCourse]--;
                if(indegree[adjCourse]==0){
                    q.offer(adjCourse);
                }
            }
        }
        return finished==numCourses?res:new int[0];
    }
}