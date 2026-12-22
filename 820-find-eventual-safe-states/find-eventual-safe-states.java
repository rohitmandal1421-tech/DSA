class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;

        List<List<Integer>> reverseGraph = new ArrayList<>();

        for(int i=0; i<n;i++){
            reverseGraph.add(new ArrayList<>());
        }
        int [] indegree = new int[n];

        for(int i=0;i<n;i++){
            for(int j : graph[i]){
                reverseGraph.get(j).add(i);
                indegree[i]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();

        for(int i=0; i<n; i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }

        List<Integer> ans = new ArrayList<>();

        while(!q.isEmpty()){
            int node = q.poll();
            ans.add(node);

            for(int neighbor : reverseGraph.get(node)){
                indegree[neighbor]--;

                if(indegree[neighbor]==0){
                    q.offer(neighbor);
                }
            }
        }
        Collections.sort(ans);
        return ans;

    }
}