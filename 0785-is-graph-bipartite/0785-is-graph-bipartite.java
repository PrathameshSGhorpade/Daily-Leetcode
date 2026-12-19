class Solution {
    private boolean bfs(int start, int color[], int[][] graph) {
        Queue<Integer> q = new LinkedList<>();
        color[start] = 0;
        q.offer(start);
        while(!q.isEmpty()) {
            int node = q.poll();
            for(int neighbor : graph[node]) {
                if(color[neighbor] == -1) {
                    color[neighbor] = 1 - color[node];
                    q.offer(neighbor);
                } else if (color[neighbor] == color[node]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int vertices = graph.length;
        int[] color = new int[vertices];
        Arrays.fill(color, -1);
        for(int node = 0; node < vertices; node++) {
            if(color[node] == -1) {
                if(!bfs(node, color, graph)) {
                    return false;
                }
            }
        }
        return true;
    }
}