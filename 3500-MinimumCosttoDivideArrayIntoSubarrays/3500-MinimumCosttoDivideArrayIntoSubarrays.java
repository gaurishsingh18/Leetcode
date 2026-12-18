// Last updated: 18/12/2026, 11:06:30
1class Solution {
2    public long minimumCost(int[] nums, int[] cost, int k) {
3        int n = nums.length;
4        long[] prefNums = new long[n];
5        long[] prefCost = new long[n];
6        prefNums[0] = nums[0];
7        prefCost[0] = cost[0];
8        for (int i = 1; i < n; i++) {
9            prefNums[i] = prefNums[i - 1] + nums[i];
10            prefCost[i] = prefCost[i - 1] + cost[i];
11        }
12
13        long totalCost = prefCost[n - 1];
14        long[] dp = new long[n + 1];
15        Arrays.fill(dp, Long.MAX_VALUE);
16        dp[0] = 0;
17
18        for (int r = 0; r < n; r++) {
19            for (int l = 0; l <= r; l++) {
20                long prevCost = (l == 0) ? 0 : prefCost[l - 1];
21                long sufCost = totalCost - prevCost;
22                long segCost = prefNums[r] * (prefCost[r] - prevCost);
23                long candidate = dp[l] + k * sufCost + segCost;
24                if (candidate < dp[r + 1]) {
25                    dp[r + 1] = candidate;
26                }
27            }
28        }
29
30        return dp[n];
31    }
32}