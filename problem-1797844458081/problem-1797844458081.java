// Last updated: 21/12/2026, 14:44:18
1class Solution {
2    public boolean possiblyEquals(String s1, String s2) {
3        int m = s1.length();
4        int n = s2.length();
5        Boolean[][][] memo = new Boolean[m + 1][n + 1][2001];
6        return dfs(s1, s2, 0, 0, 0, memo);
7    }
8
9    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
10        int m = s1.length();
11        int n = s2.length();
12        if (i == m && j == n) {
13            return diff == 0;
14        }
15        int offset = diff + 1000;
16        if (memo[i][j][offset] != null) {
17            return memo[i][j][offset];
18        }
19
20        boolean ans = false;
21
22        if (i < m && Character.isDigit(s1.charAt(i))) {
23            int val = 0;
24            for (int k = i; k < m && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
25                val = val * 10 + (s1.charAt(k) - '0');
26                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
27                    ans = true;
28                    break;
29                }
30            }
31        } else if (j < n && Character.isDigit(s2.charAt(j))) {
32            int val = 0;
33            for (int k = j; k < n && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
34                val = val * 10 + (s2.charAt(k) - '0');
35                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
36                    ans = true;
37                    break;
38                }
39            }
40        } else if (diff > 0) {
41            if (j < n && dfs(s1, s2, i, j + 1, diff - 1, memo)) {
42                ans = true;
43            }
44        } else if (diff < 0) {
45            if (i < m && dfs(s1, s2, i + 1, j, diff + 1, memo)) {
46                ans = true;
47            }
48        } else {
49            if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
50                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
51            }
52        }
53
54        memo[i][j][offset] = ans;
55        return ans;
56    }
57}