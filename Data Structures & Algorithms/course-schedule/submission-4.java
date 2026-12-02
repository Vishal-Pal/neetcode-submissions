class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if(prerequisites.length == 0){
            return true;
        }
        Map<Integer, List<Integer>> courseMap = new HashMap<>();
        for(int[] prerequisite:prerequisites){
            courseMap.computeIfAbsent(prerequisite[0], k->new ArrayList<>()).add(prerequisite[1]);
        }
        Set<Integer> visited = new HashSet<>();
        for(int courseNo=0;courseNo<numCourses;courseNo++){
            if(!dfs(courseNo, courseMap, visited)){
                return false;
            }
        }
        return true;
    }

    private boolean dfs(int courseNo, Map<Integer,List<Integer>> courseMap, Set<Integer> path){
        if(path.contains(courseNo)){
            return false;
        }
        List<Integer> prerequisiteCourses = courseMap.get(courseNo);
        if(prerequisiteCourses==null){
            return true;
        }
        boolean canComplete = true;
        path.add(courseNo);
        for(int prerequisiteCourse:prerequisiteCourses){
            if(!dfs(prerequisiteCourse, courseMap, path)){
                canComplete = false;
                break;
            }
        }
        path.remove(courseNo);
        courseMap.remove(courseNo);
        return canComplete;
    }
}

/**

Create a directed graph
And visit the neighbors
If a neighbor has already been visited
Then we have a cyclic dependency


[[0,1],[0,2]]

Map<Integer, List<Integer>> adjListMap;
*/