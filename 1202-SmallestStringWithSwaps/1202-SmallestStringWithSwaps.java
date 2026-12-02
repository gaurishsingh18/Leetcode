// Last updated: 02/12/2026, 14:48:12
1import java.util.*;
2
3class Solution {
4    private static class DSU {
5        int[] parent;
6        int[] rank;
7
8        DSU(int n) {
9            parent = new int[n];
10            rank = new int[n];
11            for (int i = 0; i < n; i++) {
12                parent[i] = i;
13            }
14        }
15
16        int find(int x) {
17            if (parent[x] != x) {
18                parent[x] = find(parent[x]);
19            }
20            return parent[x];
21        }
22
23        void union(int a, int b) {
24            int rootA = find(a);
25            int rootB = find(b);
26            if (rootA == rootB) {
27                return;
28            }
29            if (rank[rootA] < rank[rootB]) {
30                parent[rootA] = rootB;
31            } else if (rank[rootA] > rank[rootB]) {
32                parent[rootB] = rootA;
33            } else {
34                parent[rootB] = rootA;
35                rank[rootA]++;
36            }
37        }
38    }
39
40    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
41        int n = s.length();
42        DSU dsu = new DSU(n);
43
44        for (List<Integer> pair : pairs) {
45            dsu.union(pair.get(0), pair.get(1));
46        }
47
48        Map<Integer, List<Integer>> indexGroups = new HashMap<>();
49        Map<Integer, List<Character>> charGroups = new HashMap<>();
50
51        for (int i = 0; i < n; i++) {
52            int root = dsu.find(i);
53            indexGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
54            charGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(s.charAt(i));
55        }
56
57        char[] result = new char[n];
58        for (int root : indexGroups.keySet()) {
59            List<Integer> indices = indexGroups.get(root);
60            List<Character> chars = charGroups.get(root);
61            Collections.sort(chars);
62
63            for (int i = 0; i < indices.size(); i++) {
64                result[indices.get(i)] = chars.get(i);
65            }
66        }
67
68        return new String(result);
69    }
70}