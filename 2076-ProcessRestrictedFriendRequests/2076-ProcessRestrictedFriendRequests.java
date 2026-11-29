// Last updated: 29/11/2026, 14:42:12
1class Solution {
2    private int[] parent;
3    private int[] rank;
4
5    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
6        parent = new int[n];
7        rank = new int[n];
8        for (int i = 0; i < n; i++) {
9            parent[i] = i;
10        }
11
12        boolean[] result = new boolean[requests.length];
13
14        for (int j = 0; j < requests.length; j++) {
15            int ru = find(requests[j][0]);
16            int rv = find(requests[j][1]);
17
18            if (ru == rv) {
19                result[j] = true;
20                continue;
21            }
22
23            boolean allowed = true;
24            for (int[] res : restrictions) {
25                int rx = find(res[0]);
26                int ry = find(res[1]);
27
28                if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
29                    allowed = false;
30                    break;
31                }
32            }
33
34            result[j] = allowed;
35            if (allowed) {
36                union(ru, rv);
37            }
38        }
39
40        return result;
41    }
42
43    private int find(int x) {
44        if (parent[x] != x) {
45            parent[x] = find(parent[x]);
46        }
47        return parent[x];
48    }
49
50    private void union(int a, int b) {
51        if (rank[a] < rank[b]) {
52            parent[a] = b;
53        } else if (rank[a] > rank[b]) {
54            parent[b] = a;
55        } else {
56            parent[b] = a;
57            rank[a]++;
58        }
59    }
60}