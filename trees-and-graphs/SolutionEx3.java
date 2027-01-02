import java.util.LinkedList;
import java.util.Queue;

record State (int row, int col, int steps) {}

class UpdateMatrix {
    int m;
    int n;
    int[][] directions = new int[][] {
        {0, 1}, {1, 0}, {0, -1}, {-1, 0}
    };

    int[][] updateMatrix(int[][] mat) {
        m = mat.length;
        n = mat[0].length;
        Queue<State> queue = new LinkedList<>();
        boolean[][] seen = new boolean[m][n];
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                if (mat[row][col] == 0) {
                    queue.add(new State(row, col, 1));
                    seen[row][col] = true;
                }
            }
        }
        while (!queue.isEmpty()) {
            var state = queue.remove();
            int row = state.row(), col = state.col(), steps = state.steps();
            for (var direction: directions) {
                int nextRow = row + direction[0], nextCol = col + direction[1];
                if (valid(nextRow, nextCol, mat) && !seen[nextRow][nextCol]) {
                    seen[nextRow][nextCol] = true;
                    queue.add(new State(nextRow, nextCol, steps + 1));
                    mat[nextRow][nextCol] = steps;
                }
            }
        }
        return mat;
    }

    boolean valid(int row, int col, int[][] mat) {
        return 0 <= row && row < m && 0 <= col && col < n && mat[row][col] == 1;
    }

    void printOutMatrix(int[][] mat) {
        for (var m: mat) {
            for (var v: m) {
                System.out.print(v + " ");
            }
            System.out.println();
        }
    }
}

public class SolutionEx3 {
    public static void main(String[] args) {
        int[][] mat = new int[][] {
            {0, 0, 0},
            {0, 1, 0},
            {1, 1, 1},
        };
        var matrix = new UpdateMatrix();
        matrix.printOutMatrix(matrix.updateMatrix(mat));
    }
}