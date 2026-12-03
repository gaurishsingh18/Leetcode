// Last updated: 03/12/2026, 21:00:48
1import java.util.*;
2
3class Solution {
4    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
5        int nextGroupId = m;
6        for (int i = 0; i < n; i++) {
7            if (group[i] == -1) {
8                group[i] = nextGroupId++;
9            }
10        }
11
12        List<List<Integer>> groupGraph = new ArrayList<>();
13        for (int i = 0; i < nextGroupId; i++) {
14            groupGraph.add(new ArrayList<>());
15        }
16        int[] groupInDegree = new int[nextGroupId];
17
18        List<List<Integer>> itemGraph = new ArrayList<>();
19        for (int i = 0; i < n; i++) {
20            itemGraph.add(new ArrayList<>());
21        }
22        int[] itemInDegree = new int[n];
23
24        for (int v = 0; v < n; v++) {
25            for (int u : beforeItems.get(v)) {
26                itemGraph.get(u).add(v);
27                itemInDegree[v]++;
28                if (group[u] != group[v]) {
29                    groupGraph.get(group[u]).add(group[v]);
30                    groupInDegree[group[v]]++;
31                }
32            }
33        }
34
35        List<Integer> sortedGroups = topoSort(groupGraph, groupInDegree, nextGroupId);
36        if (sortedGroups.isEmpty()) {
37            return new int[0];
38        }
39
40        List<Integer> sortedItems = topoSort(itemGraph, itemInDegree, n);
41        if (sortedItems.isEmpty()) {
42            return new int[0];
43        }
44
45        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
46        for (int item : sortedItems) {
47            itemsByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
48        }
49
50        int[] result = new int[n];
51        int idx = 0;
52        for (int g : sortedGroups) {
53            List<Integer> list = itemsByGroup.get(g);
54            if (list != null) {
55                for (int item : list) {
56                    result[idx++] = item;
57                }
58            }
59        }
60
61        return result;
62    }
63
64    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree, int totalNodes) {
65        Queue<Integer> queue = new ArrayDeque<>();
66        for (int i = 0; i < totalNodes; i++) {
67            if (inDegree[i] == 0) {
68                queue.offer(i);
69            }
70        }
71
72        List<Integer> order = new ArrayList<>();
73        while (!queue.isEmpty()) {
74            int curr = queue.poll();
75            order.add(curr);
76            for (int next : graph.get(curr)) {
77                inDegree[next]--;
78                if (inDegree[next] == 0) {
79                    queue.offer(next);
80                }
81            }
82        }
83
84        return order.size() == totalNodes ? order : Collections.emptyList();
85    }
86}