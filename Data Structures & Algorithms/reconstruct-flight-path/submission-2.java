class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        List<String> res = new ArrayList<>();
        Map<String, Queue<String>> adjQueue = new HashMap<>();
        for(List<String> ticket:tickets){
            String source = ticket.get(0);
            String dest = ticket.get(1);
            adjQueue.computeIfAbsent(source, k-> new PriorityQueue<>()).offer(dest);
        }
        dfs("JFK", adjQueue, res);
        Collections.reverse(res);
        return res;
    }

    private void dfs(String airport, Map<String, Queue<String>> adjQueue, List<String> res){
        Queue<String> adjAirports = adjQueue.get(airport);
        while(adjAirports!=null && !adjAirports.isEmpty()){
            dfs(adjAirports.poll(), adjQueue, res);
        }
        res.add(airport);
    }
}