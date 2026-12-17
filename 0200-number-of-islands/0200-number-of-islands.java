import java.util.LinkedList;
import java.util.Queue;

class Solution {
    // Mark every land cell reachable using horizontal, vertical, or diagonal moves.
    private void bfs(int startRow, int startCol,
                     char[][] grid, boolean[][] visited) {

        int rows = grid.length;
        int cols = grid[0].length;

        // Each queue entry holds a land cell whose neighbors are pending.
        Queue<int[]> cells = new LinkedList<>();

        // Mark the starting cell before adding it to the queue.
        visited[startRow][startCol] = true;
        cells.offer(new int[]{startRow, startCol});

        while (!cells.isEmpty()) {
            // Take the next cell and explore its neighbors.
            int[] current = cells.poll();
            int row = current[0];
            int col = current[1];

            // Combining these offsets covers all eight neighboring positions.
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    // Zero movement points back to the current cell.
                    if (Math.abs(dr) + Math.abs(dc) != 1) {
                        continue;
                    }

                    int nextRow = row + dr;
                    int nextCol = col + dc;

                    // Check bounds before indexing either grid.
                    if (nextRow < 0 || nextRow >= rows ||
                        nextCol < 0 || nextCol >= cols) {
                        continue;
                    }

                    // Only unvisited land cells can extend this island.
                    if (grid[nextRow][nextCol] == '1' &&
                        !visited[nextRow][nextCol]) {

                        // Mark now to prevent duplicate queue entries.
                        visited[nextRow][nextCol] = true;
                        cells.offer(new int[]{nextRow, nextCol});
                    }
                }
            }
        }
        // An empty queue means the entire island has been visited.
    }

    // Count islands by starting BFS from each unvisited land cell.
    public int numIslands(char[][] grid) {
        // An empty grid contains no islands.
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;

        // Keep visited flags across all BFS calls to avoid counting land twice.
        boolean[][] visited = new boolean[rows][cols];
        int islands = 0;

        // Scan every position to find islands that BFS has not reached.
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] == '1' && !visited[row][col]) {
                    // Count this island and mark all its connected land cells.
                    islands++;
                    bfs(row, col, grid, visited);
                }
            }
        }

        return islands;
    }
}