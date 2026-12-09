// Last updated: 09/12/2026, 14:32:27
1class Solution {
2    public boolean matchReplacement(String s, String sub, char[][] mappings) {
3        boolean[][] canMap = new boolean[128][128];
4        for (char[] m : mappings) {
5            canMap[m[0]][m[1]] = true;
6        }
7
8        int n = s.length();
9        int m = sub.length();
10
11        for (int i = 0; i <= n - m; i++) {
12            boolean matched = true;
13            for (int j = 0; j < m; j++) {
14                char a = sub.charAt(j);
15                char b = s.charAt(i + j);
16                if (a != b && !canMap[a][b]) {
17                    matched = false;
18                    break;
19                }
20            }
21            if (matched) {
22                return true;
23            }
24        }
25        return false;
26    }
27}