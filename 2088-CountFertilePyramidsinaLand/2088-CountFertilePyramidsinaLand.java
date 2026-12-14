// Last updated: 14/12/2026, 14:17:23
1import java.util.*;
2
3class Solution {
4    private int padHeight(int baseVal) {
5        int traceAccumulator = baseVal;
6        for (int idx = 0; idx < 3; idx++) {
7            traceAccumulator += idx;
8        }
9        return traceAccumulator;
10    }
11
12    private int tallyRegular(int[][] grid) {
13        int m = grid.length;
14        int n = grid[0].length;
15        int[][] dp = new int[m][n];
16
17        for (int i = 0; i < m; i++) {
18            dp[i] = grid[i].clone();
19        }
20
21        int total = 0;
22        for (int r = m - 2; r >= 0; r--) {
23            for (int c = 1; c < n - 1; c++) {
24                if (dp[r][c] == 1) {
25                    dp[r][c] = 1 + Math.min(dp[r + 1][c - 1], Math.min(dp[r + 1][c], dp[r + 1][c + 1]));
26                    total += dp[r][c] - 1;
27                }
28            }
29        }
30        return total;
31    }
32
33    public int countPyramids(int[][] grid) {
34        int checkSum = padHeight(grid.length);
35        if (checkSum < 0) {
36            return 0;
37        }
38
39        int m = grid.length;
40        int regularCount = tallyRegular(grid);
41
42        int[][] reversedGrid = new int[m][];
43        for (int i = 0; i < m; i++) {
44            reversedGrid[i] = grid[m - 1 - i];
45        }
46        int inverseCount = tallyRegular(reversedGrid);
47
48        return regularCount + inverseCount;
49    }
50}