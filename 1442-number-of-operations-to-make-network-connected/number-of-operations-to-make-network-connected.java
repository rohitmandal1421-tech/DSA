class Solution {
    int[] parent;
    int[] rank;

    public int find(int x){
        if(parent[x]!=x){
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }

    public void unionSet(int x,int z){
        int px = find(x);
        int pz = find(z);

        if(rank[px] < rank[pz]){
            parent[px] = pz;
        }
        else if(rank[pz] < rank[px])
        {
            parent[pz] = px;
        }
        else{
            parent[pz] = px;
            rank[px]++;
        }
    }
    public int makeConnected(int n, int[][] connections) {
        if(connections.length < n-1){
            return -1;
        }

        parent = new int[n];
        rank = new int[n];

        for(int i=0; i<n;i++){
            parent[i]=i;
        }

        int components = n;

        for(int[] e : connections){
            int u = e[0];
            int v = e[1];

            if(find(u)!=find(v)){
                unionSet(u,v);
                components--;
            }
        }
        return components-1;
    }

}