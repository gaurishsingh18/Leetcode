// Last updated: 01/01/2027, 21:09:03
1class Solution {
2    public int longestArithmetic(int[] nums) {
3        int n = nums.length;
4        int[] left = new int[n];
5        int[] right = new int[n];
6        left[0] = 1;
7        left[1] = 2;
8        int ans = 2;
9        for (int i = 2; i < n; i++) {
10            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
11                left[i] = left[i - 1] + 1;
12            } else {
13                left[i] = 2;
14            }
15            ans = Math.max(ans, left[i]);
16        }
17        right[n - 1] = 1;
18        right[n - 2] = 2;
19        for (int i = n - 3; i >= 0; i--) {
20            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
21                right[i] = right[i + 1] + 1;
22            } else {
23                right[i] = 2;
24            }
25        }
26        for (int i = 0; i < n; i++) {
27            if (i > 0) {
28                ans = Math.max(ans, left[i - 1] + 1);
29            }
30            if (i < n - 1) {
31                ans = Math.max(ans, right[i + 1] + 1);
32            }
33            if (i > 0 && i < n - 1) {
34                long diffSum = (long) nums[i + 1] - nums[i - 1];
35                if (diffSum % 2 == 0) {
36                    long d = diffSum / 2;
37                    int lLen = 1;
38                    if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) {
39                        lLen = left[i - 1];
40                    }
41                    int rLen = 1;
42                    if (i <= n - 3 && (long) nums[i + 2] - nums[i + 1] == d) {
43                        rLen = right[i + 1];
44                    }
45                    ans = Math.max(ans, lLen + 1 + rLen);
46                }
47            }
48        }
49        return ans;
50    }
51}