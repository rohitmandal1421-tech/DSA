class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> graph = new ArrayList<>();

        for(int i=0; i<=n; i++){
            graph.add(new ArrayList<>());
        }
         
        for(int[] e : times){
            int u = e[0];
            int v = e[1];
            int w = e[2];

            graph.get(u).add(new int[]{v,w});
        }

        int[] dist = new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);

        pq.offer(new int[]{0,k});
        dist[k] = 0;

        while(!pq.isEmpty()){
            int[] current = pq.poll();
            int distance = current[0];
            int node = current[1];

            if(distance > dist[node]){
                continue;
            } 

            for(int[] edge : graph.get(node)){
                int neighbor = edge[0];
                int time = edge[1];

                int newDistance = distance + time;

                if(newDistance < dist[neighbor]){
                    pq.offer(new int[]{newDistance,neighbor});
                    dist[neighbor] = newDistance;
                }
            }
        }
        int maxTime = 0;

        for(int i=1;i<=n;i++){
        if(dist[i]==Integer.MAX_VALUE){
            return -1;
        }
        maxTime = Math.max(maxTime,dist[i]);
    }
    return maxTime;
}
}