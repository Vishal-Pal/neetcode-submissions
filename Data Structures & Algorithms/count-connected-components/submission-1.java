class Solution {
    
    public int countComponents(int n, int[][] edges) {
        DisjointSet ds = new DisjointSet(n);
        for(int[] edge:edges){
            ds.union(edge[0], edge[1]);
        }
        return ds.getComponentCount();
    }

    class DisjointSet{
        int[] parent;
        int[] rank;
        int componentCount;
        public DisjointSet(int n){
            parent = new int[n];
            for(int i=0;i<n;i++){
                parent[i]=i;
            }
            rank = new int[n];
            componentCount = n;
        }
        private int find(int u){
            if(parent[u]!=u){
                parent[u] = find(parent[u]);
            }
            return parent[u];
        }

        public void union(int u, int v){
            int parentU = find(u);
            int parentV = find(v);
            if(parentU == parentV){ // Already connected
                return;
            }
            if(rank[parentV]>rank[parentU]){
                parent[parentU] = parentV;
            } else{
                parent[parentV] = parentU;
            }
            if(rank[parentV]==rank[parentU]){
                rank[parentU]++;
            }
            componentCount--; // Because these components are unified now
        }

        public int getComponentCount(){
            return componentCount;
        }
    }
    
}