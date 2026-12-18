class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        Queue<int[]> q = new LinkedList<>();
        int[][] dist = new int[rows][cols];
        for(int row = 0; row < rows; row++) {
            Arrays.fill(dist[row], -1);
        }
        for(int row = 0; row < rows; row++) {
            for(int col = 0; col < cols; col++) {
                if(mat[row][col] == 0) {
                    dist[row][col] = 0;
                    q.offer(new int[]{row, col});
                } else {
                    dist[row][col] = -1;
                }
            }
        }
        int dRow[] = {-1, 1, 0, 0};
        int dCol[] = {0, 0, -1, 1};
        while(!q.isEmpty()) {
            int[] cell = q.poll();
            int row = cell[0];
            int col = cell[1];
            for(int dir = 0; dir < 4; dir++) {
                int nextRow = row + dRow[dir];
                int nextCol = col + dCol[dir];
                if(nextRow >=0 && nextCol >= 0 && nextRow< rows && nextCol < cols && dist[nextRow][nextCol] == -1) {
                    dist[nextRow][nextCol] = dist[row][col] + 1;
                    q.offer(new int[]{nextRow, nextCol});
                }
            }
        }
        return dist;
    }
}