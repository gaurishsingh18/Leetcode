// Last updated: 04/12/2026, 20:44:55
1class Solution {
2    public int maximumSaleItems(int[][] items, int budget) {
3        int n = items.length;
4        int[] gain = new int[n];
5        int minPrice = Integer.MAX_VALUE;
6
7        for (int i = 0; i < n; i++) {
8            minPrice = Math.min(minPrice, items[i][1]);
9            for (int j = 0; j < n; j++) {
10                if (i != j && items[j][0] % items[i][0] == 0) {
11                    gain[i]++;
12                }
13            }
14        }
15
16        int[] dp = new int[budget + 1];
17        Arrays.fill(dp, -1);
18        dp[0] = 0;
19
20        for (int i = 0; i < n; i++) {
21            int price = items[i][1];
22            int itemGain = 1 + gain[i];
23            for (int c = budget; c >= price; c--) {
24                if (dp[c - price] != -1) {
25                    dp[c] = Math.max(dp[c], dp[c - price] + itemGain);
26                }
27            }
28        }
29
30        int ans = 0;
31        for (int c = 0; c <= budget; c++) {
32            if (dp[c] != -1) {
33                ans = Math.max(ans, dp[c] + (budget - c) / minPrice);
34            }
35        }
36
37        return ans;
38    }
39}