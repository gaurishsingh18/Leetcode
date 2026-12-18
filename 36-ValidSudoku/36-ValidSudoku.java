// Last updated: 18/12/2026, 11:13:18
1class Solution {
2    public boolean isValidSudoku(char[][] board) {
3        boolean[][] rows = new boolean[9][9];
4        boolean[][] cols = new boolean[9][9];
5        boolean[][] boxes = new boolean[9][9];
6
7        for (int r = 0; r < 9; r++) {
8            for (int c = 0; c < 9; c++) {
9                char ch = board[r][c];
10                if (ch == '.') {
11                    continue;
12                }
13                int d = ch - '1';
14                int box = (r / 3) * 3 + (c / 3);
15                if (rows[r][d] || cols[c][d] || boxes[box][d]) {
16                    return false;
17                }
18                rows[r][d] = true;
19                cols[c][d] = true;
20                boxes[box][d] = true;
21            }
22        }
23        return true;
24    }
25}