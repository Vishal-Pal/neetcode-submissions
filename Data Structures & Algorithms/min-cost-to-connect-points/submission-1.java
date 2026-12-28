class Solution {
    public int minCostConnectPoints(int[][] points) {
        int minCost = 0;
        int numPoints = points.length;
        boolean[] visited = new boolean[numPoints];
        // [weight, node]
        Queue<int[]> minHeap = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        minHeap.offer(new int[]{0,0});
        while(!minHeap.isEmpty()){
            int[] wtNode = minHeap.poll();
            int node = wtNode[1];
            if(visited[node]){
                continue;
            }
            visited[node] = true;
            minCost+=wtNode[0];
            int[] nodePoint = points[node];
            for(int adj=0;adj<numPoints;adj++){
                if(adj == node || visited[adj]){
                    continue;
                }
                int[] adjPoint = points[adj];
                int weight = Math.abs(nodePoint[0]-adjPoint[0])+Math.abs(nodePoint[1]-adjPoint[1]);
                minHeap.offer(new int[]{weight, adj});
            }
        }
        return minCost;
    }
}
