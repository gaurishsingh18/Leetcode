// Last updated: 15/12/2026, 20:00:35
1import java.util.*;
2
3class Solution {
4    public int[][] findFarmland(int[][] land) {
5        int m = land.length;
6        int n = land[0].length;
7        List<int[]> result = new ArrayList<>();
8
9        for (int r = 0; r < m; r++) {
10            for (int c = 0; c < n; c++) {
11                if (land[r][c] == 1) {
12                    int r2 = r;
13                    int c2 = c;
14
15                    while (r2 + 1 < m && land[r2 + 1][c] == 1) {
16                        r2++;
17                    }
18                    while (c2 + 1 < n && land[r][c2 + 1] == 1) {
19                        c2++;
20                    }
21
22                    for (int i = r; i <= r2; i++) {
23                        for (int j = c; j <= c2; j++) {
24                            land[i][j] = 0;
25                        }
26                    }
27
28                    result.add(new int[]{r, c, r2, c2});
29                }
30            }
31        }
32
33        return result.toArray(new int[result.size()][]);
34    }
35}