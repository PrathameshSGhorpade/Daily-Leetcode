class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for(int[] edge : prerequisites) {
            adj.get(edge[1]).add(edge[0]);
        }
        boolean vis[] = new boolean[numCourses];
        boolean pathVis[] = new boolean[numCourses];
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < numCourses; i++) {
            if(!vis[i]) {
                if(dfsHasCycle(i, adj, vis, pathVis, st)) {
                    return new int[0];
                }
            }
        }
        int order[] = new int[numCourses];
        for(int i = 0; i < numCourses; i++) {
            order[i] = st.pop();
        }
        return order;
    }
    private boolean dfsHasCycle(int node, List<List<Integer>> adj, boolean vis[], boolean pathVis[], Stack<Integer> st) {
        vis[node] = true;
        pathVis[node] = true;
        for(int next : adj.get(node)) {
            if(!vis[next]) {
                if(dfsHasCycle(next, adj, vis, pathVis, st)) {
                    return true;
                }
            } else if(pathVis[next]) {
                return true;
            }
        }
        pathVis[node] = false;
        st.push(node);
        return false;
    }
}