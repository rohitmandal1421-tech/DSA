class Solution {
    int[] parent;
    int[] rank;
    
    public int find(int x){
        if(parent[x]!=x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x, int z){
    int px = find(x);
    int pz = find(z);

    if(px == pz) return;

    if(px < pz){
        parent[pz] = px;
    }
    else{
        parent[px] = pz;
    }
}
    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        parent = new int[26];

        for(int i=0; i<26; i++){
            parent[i]=i;
        }

        for(int i=0; i<s1.length(); i++){
            int x = s1.charAt(i) - 'a';
            int y = s2.charAt(i) - 'a';

            union(x,y);
        }

        StringBuilder ans = new StringBuilder();

        for(int i=0; i<baseStr.length(); i++){
            int x = baseStr.charAt(i) - 'a';
            int root = find(x);
            
            ans.append((char)(root + 'a'));
        }
        return ans.toString();
    }
}