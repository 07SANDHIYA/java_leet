
import java.util.*;

class Solution {
    public void gameOfLife(int[][] board) {

        int m = board.length;
        int n = board[0].length;

        int[][] dir = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
        };

        // Step 1: Calculate live neighbors
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                int count = 0;

                // Check all 8 neighbors
                for (int[] d : dir) {

                    int r = i + d[0];
                    int c = j + d[1];

                    if (r >= 0 && r < m &&
                        c >= 0 && c < n &&
                        Math.abs(board[r][c]) == 1) {

                        count++;
                    }
                }

                // Step 2: Apply Game of Life rules

                // Live cell dies
                if (board[i][j] == 1 &&
                    (count < 2 || count > 3)) {

                    board[i][j] = -1;
                }

                // Dead cell becomes alive
                else if (board[i][j] == 0 &&
                         count == 3) {

                    board[i][j] = 2;
                }
            }
        }

        // Step 3: Convert temporary values into final values
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (board[i][j] == -1) {
                    board[i][j] = 0;
                }

                else if (board[i][j] == 2) {
                    board[i][j] = 1;
                }
            }
        }
    }
}
