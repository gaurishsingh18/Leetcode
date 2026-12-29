// Last updated: 29/12/2026, 20:12:41
1class Solution {
2    public int maxProfit(int n, int[][] edges, int[] score) {
3        int[] need = new int[n];
4        for (int[] e : edges) {
5            need[e[1]] |= 1 << e[0];
6        }
7
8        int total = 1 << n;
9        int[] dp = new int[total];
10        java.util.Arrays.fill(dp, -1);
11        dp[0] = 0;
12
13        for (int mask = 0; mask < total; mask++) {
14            if (dp[mask] == -1) continue;
15            int pos = Integer.bitCount(mask) + 1;
16            int rem = ((total - 1) ^ mask);
17            while (rem > 0) {
18                int bit = rem & -rem;
19                int i = Integer.numberOfTrailingZeros(bit);
20                if ((mask & need[i]) == need[i]) {
21                    int next = mask | bit;
22                    int val = dp[mask] + score[i] * pos;
23                    if (val > dp[next]) {
24                        dp[next] = val;
25                    }
26                }
27                rem ^= bit;
28            }
29        }
30
31        return dp[total - 1];
32    }
33}