// Last updated: 28/12/2026, 14:26:43
1class Solution {
2    public int minLights(int[] lights) {
3        int n = lights.length;
4        int[] diff = new int[n + 1];
5
6        for (int i = 0; i < n; i++) {
7            if (lights[i] > 0) {
8                int left = Math.max(0, i - lights[i]);
9                int right = Math.min(n - 1, i + lights[i]);
10                diff[left]++;
11                diff[right + 1]--;
12            }
13        }
14
15        int count = 0;
16        int current = 0;
17        int coveredUntil = -1;
18
19        for (int i = 0; i < n; i++) {
20            current += diff[i];
21            if (current == 0 && i > coveredUntil) {
22                count++;
23                coveredUntil = i + 2;
24            }
25        }
26
27        return count;
28    }
29}