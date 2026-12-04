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
        if(q.isEmpty()){
            return new int[0];
        }
        while(!q.isEmpty()){
            int course = q.poll();
            courseSet.add(course);
            List<Integer> adjCourses = courseMap.get(course);
            if(adjCourses==null){
                continue;
            }
            for(int adjCourse:adjCourses){
                if(courseSet.contains(adjCourse)){
                    continue;
                }
                indegree[adjCourse]--;
                if(indegree[adjCourse]==0){
                    q.offer(adjCourse);
                }
            }
        }
        if(courseSet.size()!=numCourses){
            return new int[0];
        }
        int[] res = new int[numCourses];
        int ind=0;
        for(int course:courseSet){
            res[ind++]=course;
        }
        return res;
    }
}

/**

Input: numCourses = 3, prerequisites = [[1,0]]

Output: [0,1,2]
   
   0->1
      ^
      |
      2

[1,2]


Input: numCourses = 3, prerequisites = [[0,1],[1,2],[2,0]]



    
0<---1
 \   ^
  \  |
   \ |
    >2


    q.add()

    Set finishedCourses


*/