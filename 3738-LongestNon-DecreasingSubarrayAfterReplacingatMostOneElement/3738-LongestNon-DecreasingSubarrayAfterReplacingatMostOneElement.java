// Last updated: 16/12/2026, 18:22:02
1class Solution {
2    public int longestSubarray(int[] nums) {
3        int n = nums.length;
4        if (n <= 2) {
5            return n;
6        }
7        int[] left = new int[n];
8        int[] right = new int[n];
9        left[0] = 1;
10        int ans = 1;
11        for (int i = 1; i < n; i++) {
12            if (nums[i] >= nums[i - 1]) {
13                left[i] = left[i - 1] + 1;
14            } else {
15                left[i] = 1;
16            }
17            ans = Math.max(ans, left[i]);
18        }
19        right[n - 1] = 1;
20        for (int i = n - 2; i >= 0; i--) {
21            if (nums[i] <= nums[i + 1]) {
22                right[i] = right[i + 1] + 1;
23            } else {
24                right[i] = 1;
25            }
26        }
27        ans = Math.max(ans, 1 + right[1]);
28        ans = Math.max(ans, left[n - 2] + 1);
29        for (int i = 1; i < n - 1; i++) {
30            if (nums[i - 1] <= nums[i + 1]) {
31                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
32            } else {
33                ans = Math.max(ans, Math.max(left[i - 1] + 1, 1 + right[i + 1]));
34            }
35        }
36        return ans;
37    }
38}