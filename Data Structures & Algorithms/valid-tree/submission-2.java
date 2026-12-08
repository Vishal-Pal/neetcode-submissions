class Solution {
    int[] parent;
    int components;
    public boolean validTree(int n, int[][] edges) {
        if(edges.length != n-1){
            return false;
        }
        parent = new int[n];
        components = n;
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        for(int[] edge:edges){
            if(!union(edge[0], edge[1])){
                return false;
            }
        }
        return components==1;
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
        components--;
        parent[parentV]=parentU;
        return true;
    }
}