class Solution {
    private boolean dfs(int node, int visited[], int pathVis[], int safe[], int graph[][]) {
        visited[node] = 1;
        pathVis[node] = 1;
        for(int neighbor : graph[node]) {
            if(visited[neighbor] == 0) {
                if(!dfs(neighbor, visited, pathVis, safe, graph)) {
                    return false;
                }
            }
            else if(pathVis[neighbor] == 1) {
                return false;
            }
            else if(safe[neighbor] == 0) {
                return false;
            }
        }
        pathVis[node] = 0;
        safe[node] = 1;
        return true;
    } 

    public List<Integer> eventualSafeNodes(int[][] graph) {
        int vertices = graph.length;
        int visited[] = new int[vertices];
        int pathVis[] = new int[vertices];
        int safe[] = new int[vertices];
        for(int node = 0; node < vertices; node++) {
            if(visited[node] == 0) {
                dfs(node, visited, pathVis, safe, graph);
            }
        }
        List<Integer> ans = new ArrayList<>();
        for(int node = 0; node < vertices; node++) {
            if(safe[node] == 1) {
                ans.add(node);
            }
        }
        return ans;
    }
}