import java.util.*;

public class OrchardSizes {

    static int rows, cols;
    static char[][] matrix;
    static boolean[][] visited;

    // traversal on all 8 possible directions
    static int[] dr = {-1, -1, -1,  0, 0,  1, 1, 1};
    static int[] dc = {-1,  0,  1, -1, 1, -1, 0, 1};

    public static void main(String[] args) {
        matrix = new char[][] {
            {'T', 'T', 'O', 'O'},
            {'O', 'T', 'O', 'T'},
            {'T', 'T', 'O', 'T'},
            {'O', 'T', 'T', 'T'}
        };

        List<Integer> sizes = computeOrchardSizes(matrix);

        System.out.println("Orchard sizes: " + sizes);
    }

    public static List<Integer> computeOrchardSizes(char[][] grid) {
        rows = grid.length;
        cols = grid[0].length;
        visited = new boolean[rows][cols];

        List<Integer> orchardSizes = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 'T' && !visited[i][j]) {
                    int size = dfs(i, j);
                    orchardSizes.add(size);
                }
            }
        }

        // Sort descending so largest orchard is listed first
        orchardSizes.sort(Collections.reverseOrder());
        return orchardSizes;
    }

    // Depth-First Search to explore all connected trees
    private static int dfs(int r, int c) {
        visited[r][c] = true;
        int count = 1;

        for (int d = 0; d < 8; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];

            if (isValid(nr, nc) && matrix[nr][nc] == 'T' && !visited[nr][nc]) {
                count += dfs(nr, nc);
            }
        }

        return count;
    }

    private static boolean isValid(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }
}