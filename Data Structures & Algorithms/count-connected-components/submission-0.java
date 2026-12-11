class Solution {
    int[] parent;
    int components;
    public int countComponents(int n, int[][] edges) {
        parent = new int[n];
        components = n;
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        for(int[] edge:edges){
            union(edge[0], edge[1]);
        }
        return components;
    }

    private int find(int u){
        if(parent[u]!=u){
            parent[u] = find(parent[u]);
        }
        return parent[u];
    }

    private void union(int u, int v){
        int parentU = find(u);
        int parentV = find(v);
        if(parentU == parentV){ // Already connected
            return;
        }
        parent[parentV]=parentU;
        components--; // Because these components are unified now
    }
}