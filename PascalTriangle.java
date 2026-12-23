public class PascalTriangle {
    public static void main(String[] args) {
        int rows = 5;
        int[][] t = new int[rows][];

        for (int r = 0; r < rows; r++) {
            t[r] = new int[r + 1];
            t[r][0] = 1;
            t[r][r] = 1;

            for (int c = 1; c < r; c++) {
                t[r][c] = t[r - 1][c - 1] + t[r - 1][c];
            }

            System.out.print(" ".repeat(rows - r - 1));

            for (int c = 0; c <= r; c++) {
                System.out.print(t[r][c] + (c < r ? " " : ""));
            }
            System.out.println();
        }
    }
}