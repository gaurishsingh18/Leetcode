// Last updated: 12/12/2026, 10:24:48
1class Solution {
2    public long maxProduct(int[] nums) {
3        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE, max3 = Long.MIN_VALUE;
4        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;
5
6        for (int num : nums) {
7            long val = num;
8            if (val >= max1) {
9                max3 = max2;
10                max2 = max1;
11                max1 = val;
12            } else if (val >= max2) {
13                max3 = max2;
14                max2 = val;
15            } else if (val > max3) {
16                max3 = val;
17            }
18
19            if (val <= min1) {
20                min2 = min1;
21                min1 = val;
22            } else if (val < min2) {
23                min2 = val;
24            }
25        }
26
27        long bound = 100000L;
28        long ans = Math.max(max1 * max2 * max3, min1 * min2 * max1);
29        ans = Math.max(ans, bound * max1 * max2);
30        ans = Math.max(ans, bound * min1 * min2);
31        ans = Math.max(ans, -bound * min1 * max1);
32
33        return ans;
34    }
35}