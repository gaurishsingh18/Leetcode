// Last updated: 20/12/2026, 20:26:05
1import java.util.ArrayDeque;
2import java.util.Deque;
3
4class Solution {
5    public long subArrayRanges(int[] nums) {
6        int n = nums.length;
7        long sumMax = 0;
8        long sumMin = 0;
9        Deque<Integer> stack = new ArrayDeque<>();
10
11        for (int i = 0; i <= n; i++) {
12            int curr = (i == n) ? Integer.MAX_VALUE : nums[i];
13            while (!stack.isEmpty() && nums[stack.peek()] <= curr) {
14                int mid = stack.pop();
15                int left = stack.isEmpty() ? -1 : stack.peek();
16                sumMax += (long) nums[mid] * (mid - left) * (i - mid);
17            }
18            stack.push(i);
19        }
20
21        stack.clear();
22
23        for (int i = 0; i <= n; i++) {
24            int curr = (i == n) ? Integer.MIN_VALUE : nums[i];
25            while (!stack.isEmpty() && nums[stack.peek()] >= curr) {
26                int mid = stack.pop();
27                int left = stack.isEmpty() ? -1 : stack.peek();
28                sumMin += (long) nums[mid] * (mid - left) * (i - mid);
29            }
30            stack.push(i);
31        }
32
33        return sumMax - sumMin;
34    }
35}