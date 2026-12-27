class Solution {
    int[] parent;
    int[] rank;

    public int find(int x){
        if(parent[x]!=x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void unionSet(int x,int z){
        int px = find(x);
        int pz = find(z);

        if(px == pz) return;

        if(rank[px]< rank[pz]){
            parent[px] = pz;
        }else if(rank[pz]<rank[px]){
            parent[pz] = px;
        }else{
            parent[pz] = px;
            rank[px]++;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;

        parent = new int[n+1];
        rank = new int[n+1];

        for(int i=0; i<n+1; i++){
            parent[i]=i;
        }

        for(int[] e : edges){
            int u = e[0];
            int v = e[1];
        

        if(find(u)==find(v)){
            return e;
        }
        unionSet(u,v);
    }
    return new int[0];
}
}