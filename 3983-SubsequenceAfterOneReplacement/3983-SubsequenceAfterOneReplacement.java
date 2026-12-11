// Last updated: 11/12/2026, 10:26:19
1class Solution {
2    public boolean canMakeSubsequence(String s, String t) {
3        int n = s.length();
4        int m = t.length();
5        if (n > m) {
6            return false;
7        }
8
9        int[] prefEnd = new int[n];
10        int idx = 0;
11        for (int i = 0; i < n; i++) {
12            while (idx < m && t.charAt(idx) != s.charAt(i)) {
13                idx++;
14            }
15            if (idx == m) {
16                for (int k = i; k < n; k++) {
17                    prefEnd[k] = -1;
18                }
19                break;
20            }
21            prefEnd[i] = idx;
22            idx++;
23        }
24
25        if (prefEnd[n - 1] != -1) {
26            return true;
27        }
28        if (n == 1) {
29            return true;
30        }
31
32        int[] suffStart = new int[n];
33        int rIdx = m - 1;
34        for (int i = n - 1; i >= 0; i--) {
35            while (rIdx >= 0 && t.charAt(rIdx) != s.charAt(i)) {
36                rIdx--;
37            }
38            if (rIdx < 0) {
39                for (int k = i; k >= 0; k--) {
40                    suffStart[k] = -1;
41                }
42                break;
43            }
44            suffStart[i] = rIdx;
45            rIdx--;
46        }
47
48        if (suffStart[1] >= 1) {
49            return true;
50        }
51
52        if (prefEnd[n - 2] != -1 && prefEnd[n - 2] <= m - 2) {
53            return true;
54        }
55
56        for (int i = 1; i < n - 1; i++) {
57            int left = prefEnd[i - 1];
58            int right = suffStart[i + 1];
59            if (left != -1 && right != -1 && left + 2 <= right) {
60                return true;
61            }
62        }
63
64        return false;
65    }
66}