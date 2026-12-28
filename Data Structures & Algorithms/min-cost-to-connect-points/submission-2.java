class Solution {
    public int minCostConnectPoints(int[][] points) {
        int minCost = 0;
        int numPoints = points.length;
        int[] costs = new int[numPoints];
        Arrays.fill(costs, Integer.MAX_VALUE);
        boolean[] visited = new boolean[numPoints];
        int node = 0;
        int edges = 0;
        while(edges<numPoints-1){
            visited[node] = true;
            int[] nodePoint = points[node];
            int nextNode = -1;
            for(int adj=0;adj<numPoints;adj++){
                if(visited[adj]){
                    continue;
                }
                int[] adjPoint = points[adj];
                int weight = Math.abs(nodePoint[0]-adjPoint[0])+Math.abs(nodePoint[1]-adjPoint[1]);
                if(weight<costs[adj]){
                    costs[adj] = weight;
                }
                if(nextNode == -1 || costs[adj]<costs[nextNode]){
                    nextNode = adj;
                }
            }
            minCost += costs[nextNode];
            node = nextNode;
            edges++;
        }
        return minCost;
    }
}
