class Solution {
    int[] parent;
    public boolean validTree(int n, int[][] edges) {
        if(edges.length == 0){
            return n==1;
        }
        parent = new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        for(int[] edge:edges){
            if(!union(edge[0], edge[1])){
                return false;
            }
        }
        int components = 0;
        for(int i=0;i<n;i++){
            if(i == parent[i]){
                components++;
            }
            if(components>1){
                return false;
            }
        }
        return true;
    }
    private int find(int u){
        if(parent[u]!=u){
            parent[u]=find(parent[u]);
        }
        return parent[u];
    }
    private boolean union(int u, int v){
        int parentU = find(u);
        int parentV = find(v);
        if(parentU == parentV){
            return false;
        }
        parent[parentV]=parentU;
        return true;
    }
}
/**

Tree - Directed Acyclic Graph
So for a graph to be a tree, there should be no cycles and all components shall be connected to each other/ there should be no disconnected components
So, we need to check if there are any cycles in the given graph or not
If there are, then it is not a valid tree, otherwise it is

What this means is, after complete traversal, no component shall be unvisited

We'll start the traversal from node 0 only



*/
