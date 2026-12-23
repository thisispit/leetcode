import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode #200 - Number of Islands
 * Difficulty: Medium
 *
 * Problem:
 * Given an m x n 2D binary grid grid which represents a map of '1's (land) and
 * '0's (water), return the number of islands.
 *
 * An island is surrounded by water and is formed by connecting adjacent lands
 * horizontally or vertically. You may assume all four edges of the grid are
 * all surrounded by water.
 *
 * Example 1:
 *   Input:
 *     grid = [
 *       ["1","1","1","1","0"],
 *       ["1","1","0","1","0"],
 *       ["1","1","0","0","0"],
 *       ["0","0","0","0","0"]
 *     ]
 *   Output: 1
 *
 * Example 2:
 *   Input:
 *     grid = [
 *       ["1","1","0","0","0"],
 *       ["1","1","0","0","0"],
 *       ["0","0","1","0","0"],
 *       ["0","0","0","1","1"]
 *     ]
 *   Output: 3
 *
 * Approach: Breadth-First Search (BFS) Flood Fill
 * - Scan every cell in the grid.
 * - Whenever an unvisited land cell ('1') is encountered, increment the island count
 *   and run BFS to mark every connected land cell in that island as visited.
 * - Using an explicit visited matrix keeps the input grid intact, and iterative BFS
 *   avoids recursion stack overflow on large grids.
 *
 * Time Complexity : O(m * n)  each cell is visited and enqueued at most once
 * Space Complexity: O(m * n)  for the visited matrix and BFS queue in the worst case
 */
public class Number_of_Islands {

    private static final int[][] DIRECTIONS = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
    };

    /**
     * Counts the number of connected islands in the given binary grid.
     *
     * @param grid 2D grid of '1' (land) and '0' (water)
     * @return total number of islands
     */
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0] == null || grid[0].length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int islandCount = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] == '1' && !visited[row][col]) {
                    islandCount++;
                    markIslandVisited(grid, visited, row, col);
                }
            }
        }

        return islandCount;
    }

    private void markIslandVisited(char[][] grid, boolean[][] visited, int startRow, int startCol) {
        int rows = grid.length;
        int cols = grid[0].length;

        Queue<int[]> queue = new ArrayDeque<>();
        visited[startRow][startCol] = true;
        queue.offer(new int[]{startRow, startCol});

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int row = current[0];
            int col = current[1];

            for (int[] dir : DIRECTIONS) {
                int nextRow = row + dir[0];
                int nextCol = col + dir[1];

                if (nextRow >= 0 && nextRow < rows
                        && nextCol >= 0 && nextCol < cols
                        && grid[nextRow][nextCol] == '1'
                        && !visited[nextRow][nextCol]) {
                    visited[nextRow][nextCol] = true;
                    queue.offer(new int[]{nextRow, nextCol});
                }
            }
        }
    }

    // ── Quick smoke test ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        Number_of_Islands solution = new Number_of_Islands();

        char[][] grid1 = {
            {'1', '1', '1', '1', '0'},
            {'1', '1', '0', '1', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '0', '0', '0'}
        };

        char[][] grid2 = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };

        char[][] grid3 = {
            {'0', '0'},
            {'0', '0'}
        };

        char[][] grid4 = {
            {'1'}
        };

        char[][] grid5 = {
            {'1', '0'},
            {'0', '1'}
        };

        System.out.println("Test 1: " + solution.numIslands(grid1));            // Expected: 1
        System.out.println("Test 2: " + solution.numIslands(grid2));            // Expected: 3
        System.out.println("Test 3: " + solution.numIslands(grid3));            // Expected: 0
        System.out.println("Test 4: " + solution.numIslands(grid4));            // Expected: 1
        System.out.println("Test 5: " + solution.numIslands(grid5));            // Expected: 2
        System.out.println("Test 6: " + solution.numIslands(new char[0][0]));   // Expected: 0
        System.out.println("Test 7: " + solution.numIslands(null));             // Expected: 0
    }
}
