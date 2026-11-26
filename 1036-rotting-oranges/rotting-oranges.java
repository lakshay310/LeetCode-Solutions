import java.util.*;

class Solution {
    class Pair {
        int row;
        int col;
        int time;
        Pair(int _row, int _col, int _tm) {
            this.row = _row;
            this.col = _col;
            this.time = _tm;
        }
    }
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair> qu = new LinkedList<>();
        int[][] vis = new int[n][m];
        int freshCount = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    qu.add(new Pair(i, j, 0));
                    vis[i][j] = 2;
                } else if (grid[i][j] == 1) {
                    freshCount++;
                }
            }
        }
        if (freshCount == 0) {
            return 0;
        }

        int tm = 0;
        int rottenConverted = 0;
        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, 1, 0, -1};
        while (!qu.isEmpty()) {
            Pair current = qu.poll();
            int r = current.row;
            int c = current.col;
            int t = current.time;
            tm = Math.max(tm, t);

            for (int i = 0; i < 4; i++) {
                int nrow = r + dRow[i];
                int ncol = c + dCol[i];

                if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m
                        && vis[nrow][ncol] != 2 && grid[nrow][ncol] == 1) {
                    vis[nrow][ncol] = 2;
                    qu.add(new Pair(nrow, ncol, t + 1));
                    rottenConverted++;
                }
            }
        }
        if (rottenConverted != freshCount) {
            return -1;
        }

        return tm;
    }
}