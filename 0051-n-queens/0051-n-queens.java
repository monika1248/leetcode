
import java.util.*;

class Solution {

    List<List<String>> result = new ArrayList<>();

    boolean[] cols;
    boolean[] diag1;
    boolean[] diag2;

    char[][] board;
    int n;

    public List<List<String>> solveNQueens(int n) {

        this.n = n;

        board = new char[n][n];

        cols = new boolean[n];
        diag1 = new boolean[2 * n - 1];
        diag2 = new boolean[2 * n - 1];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        backtrack(0);

        return result;
    }

    void backtrack(int row) {

        // All queens are placed
        if (row == n) {

            List<String> solution = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                solution.add(new String(board[i]));
            }

            result.add(solution);
            return;
        }

        // Try every column
        for (int col = 0; col < n; col++) {

            int d1 = row - col + n - 1;
            int d2 = row + col;

            // Check whether position is safe
            if (cols[col] || diag1[d1] || diag2[d2]) {
                continue;
            }

            // Place queen
            board[row][col] = 'Q';

            cols[col] = true;
            diag1[d1] = true;
            diag2[d2] = true;

            // Move to next row
            backtrack(row + 1);

            // Backtracking: remove queen
            board[row][col] = '.';

            cols[col] = false;
            diag1[d1] = false;
            diag2[d2] = false;
        }
    }
}
