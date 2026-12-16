class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        // Vertex to Vertex and Time Adjacency Map
        Map<Integer, List<int[]>> adjMap = new HashMap<>();
        for(int[] edge:times){
            int v1 = edge[0]-1;
            int v2 = edge[1]-1;
            int time = edge[2];
            adjMap.computeIfAbsent(v1, t->new ArrayList<>()).add(new int[]{v2, time});
        }
        int[] minTime = new int[n];
        Arrays.fill(minTime, Integer.MAX_VALUE);
        minTime[k-1]=0;
        // Time to Vertex Priority Queue
        Queue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        pq.offer(new int[]{0,k-1});
        while(!pq.isEmpty()){
            int[] timeVertex = pq.poll();
            int time = timeVertex[0];
            int vertex = timeVertex[1];
            // Reached here in shorter time already, so skip
            if(time>minTime[vertex]){
                continue;
            }
            List<int[]> neighbors = adjMap.get(vertex);
            if(neighbors == null){
                continue;
            }
            for(int[] neighbor:neighbors){
                int neighborVertex = neighbor[0];
                int neighborTime = time+neighbor[1];
                if(neighborTime<minTime[neighborVertex]){
                    minTime[neighborVertex] = neighborTime;
                    pq.offer(new int[]{neighborTime, neighborVertex});
                }
            }
        }
        int res = Integer.MIN_VALUE;
        for(int time:minTime){
            if(time == Integer.MAX_VALUE){
                return -1;
            }
            res = Math.max(res, time);
        }
        return res;
    }
}