class Solution {
    private boolean hasCycle(int course, int visited[], int pathVis[], ArrayList<ArrayList<Integer>> adj) {
        visited[course] = 1;
        pathVis[course] = 1;
        for(int nextCourse : adj.get(course)) {
            if(visited[nextCourse] == 0) {
                if(hasCycle(nextCourse, visited, pathVis, adj)) {
                    return true;
                }
            }
            else if(pathVis[nextCourse] == 1) {
                return true;
            }
        }
        pathVis[course] = 0;
        return false;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for(int[] pairValue : prerequisites) {
            int courses = pairValue[0];
            int prerequisite = pairValue[1];
            adj.get(prerequisite).add(courses);
        }
        int visited[] = new int[numCourses];
        int pathVis[] = new int[numCourses];
        for(int course = 0; course < numCourses; course++) {
            if(visited[course] == 0) {
                if(hasCycle(course, visited, pathVis, adj)) {
                    return false;
                }
            }
        }
        return true;
    }
}