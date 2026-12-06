// Last updated: 06/12/2026, 23:10:50
1class Solution {
2    public int[][] validArrangement(int[][] pairs) {
3        Map<Integer, Deque<Integer>> adj = new HashMap<>();
4        Map<Integer, Integer> outDeg = new HashMap<>();
5        Map<Integer, Integer> inDeg = new HashMap<>();
6
7        for (int[] p : pairs) {
8            int u = p[0], v = p[1];
9            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
10            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1);
11            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1);
12        }
13
14        int start = pairs[0][0];
15        for (int u : outDeg.keySet()) {
16            int out = outDeg.getOrDefault(u, 0);
17            int in = inDeg.getOrDefault(u, 0);
18            if (out - in == 1) {
19                start = u;
20                break;
21            }
22        }
23
24        List<Integer> path = new ArrayList<>();
25        Deque<Integer> stack = new ArrayDeque<>();
26        stack.push(start);
27
28        while (!stack.isEmpty()) {
29            int curr = stack.peek();
30            Deque<Integer> neighbors = adj.get(curr);
31            if (neighbors != null && !neighbors.isEmpty()) {
32                stack.push(neighbors.pollFirst());
33            } else {
34                path.add(stack.pop());
35            }
36        }
37        Collections.reverse(path);
38        int[][] ans = new int[pairs.length][2];
39        for (int i = 0; i < path.size() - 1; i++) {
40            ans[i][0] = path.get(i);
41            ans[i][1] = path.get(i + 1);
42        }
43        return ans;
44    }
45}