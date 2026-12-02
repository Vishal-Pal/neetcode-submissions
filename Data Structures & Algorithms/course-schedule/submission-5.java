class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if(prerequisites.length == 0){
            return true;
        }
        Map<Integer, List<Integer>> courseMap = new HashMap<>();
        int[] indegree = new int[numCourses];
        for(int[] prerequisite:prerequisites){
            int course = prerequisite[0];
            int prerequisiteCourse = prerequisite[1];
            courseMap.computeIfAbsent(course, k->new ArrayList<>()).add(prerequisiteCourse);
            indegree[prerequisiteCourse]++;
        }
        Queue<Integer> q = new ArrayDeque<>();
        for(int course=0;course<numCourses;course++){
            if(indegree[course]==0){
                q.offer(course);
            }
        }
        int finishedCourses = 0;
        while(!q.isEmpty()){
            int course = q.poll();
            finishedCourses++;
            List<Integer> prerequisiteCourses = courseMap.get(course);
            if(prerequisiteCourses == null){
                continue;
            }
            for(int prerequisiteCourse:prerequisiteCourses){
                indegree[prerequisiteCourse]--;
                if(indegree[prerequisiteCourse] == 0){
                    q.offer(prerequisiteCourse);
                }
            }
        }
        return finishedCourses == numCourses;
    }
}