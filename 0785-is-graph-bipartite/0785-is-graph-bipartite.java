class Solution {
    private boolean dfs(int node, int currColor, int color[], int[][] graph) {
        color[node] = currColor;
        for(int neighbor : graph[node]) {
            if(color[neighbor] == -1) {
                if(!dfs(neighbor, 1 - currColor, color, graph)) {
                    return false;
                }
            }
            else if(color[neighbor] == currColor) {
                return false;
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
                if(!dfs(node, 0, color, graph)) {
                    return false;
                }
            }
        }
        return true;
    }
}