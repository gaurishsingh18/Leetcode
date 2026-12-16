// Last updated: 16/12/2026, 18:21:36
1class Solution {
2    public int longestSubarray(int[] nums) {
3        int n = nums.length;
4        if (n <= 2) {
5            return n;
6        }
7
8        int[] left = new int[n];
9        int[] right = new int[n];
10
11        left[0] = 1;
12        int ans = 1;
13        for (int i = 1; i < n; i++) {
14            if (nums[i] >= nums[i - 1]) {
15                left[i] = left[i - 1] + 1;
16            } else {
17                left[i] = 1;
18            }
19            ans = Math.max(ans, left[i]);
20        }
21
22        right[n - 1] = 1;
23        for (int i = n - 2; i >= 0; i--) {
24            if (nums[i] <= nums[i + 1]) {
25                right[i] = right[i + 1] + 1;
26            } else {
27                right[i] = 1;
28            }
29        }
30
31        ans = Math.max(ans, 1 + right[1]);
32        ans = Math.max(ans, left[n - 2] + 1);
33
34        for (int i = 1; i < n - 1; i++) {
35            if (nums[i - 1] <= nums[i + 1]) {
36                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
37            } else {
38                ans = Math.max(ans, Math.max(left[i - 1] + 1, 1 + right[i + 1]));
39            }
40        }
41
42        return ans;
43    }
44}