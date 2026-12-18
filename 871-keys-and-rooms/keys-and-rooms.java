class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        dfs(0,visited,rooms);
        for(int i=0; i<n; i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }
    private void dfs(int node,boolean[] visited,List<List<Integer>> rooms){
        visited[node] = true;

        for(int key : rooms.get(node)){
            if(!visited[key]){
                dfs(key,visited,rooms);
            }
        }
    }
}