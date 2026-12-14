class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        DisjointSet ds = new DisjointSet(edges.length);
        for(int[] edge:edges){
            if(!ds.union(edge[0], edge[1])){
                return edge;
            }
        }
        return new int[0];
    }

    class DisjointSet{
        int[] parent;
        int[] size;
        public DisjointSet(int n){
            parent = new int[n+1];
            size = new int[n+1];
            for(int i=0;i<=n;i++){
                parent[i]=i;
                size[i]=1;
            }
        }
        private int find(int u){
            if(parent[u]==u){
                return u;
            }
            return parent[u]=find(parent[u]);
        }
        public boolean union(int u, int v){
            int parentU = find(u);
            int parentV = find(v);
            if(parentU == parentV){
                return false;
            }
            if(size[u]>size[v]){
                parent[parentV]=parentU;
                size[u]+=size[v];
            } else{
                parent[parentU]=parentV;
                size[v]+=size[u];
            }
            return true;
        }
    }
}
