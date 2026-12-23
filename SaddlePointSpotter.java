public class SaddlePointSpotter {
    public static void main(String[] args) {
        int[][] grid = { { 3, 7, 8 }, { 9, 11, 13 }, { 15, 16, 17 } };
        System.out.println(find(grid));
    }

    static String find(int[][] grid) {
        for (int r = 0; r < grid.length; r++) {
            int c = 0;
            boolean tie = false;
            for (int j = 1; j < grid[r].length; j++) {
                if (grid[r][j] < grid[r][c]) {
                    c = j;
                    tie = false;
                } else if (grid[r][j] == grid[r][c]) {
                    tie = true;
                }
            }
            if (tie)
                continue;

            boolean isMax = true;
            for (int i = 0; i < grid.length; i++) {
                if (i != r && grid[i][c] >= grid[r][c]) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                return "Saddle Point: " + grid[r][c] + " at (Row " + (r + 1) + ", Col " + (c + 1) + ")";
            }
        }
        return "Saddle Point not found";
    }
}