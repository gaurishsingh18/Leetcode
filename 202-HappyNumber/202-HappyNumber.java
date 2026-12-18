// Last updated: 18/12/2026, 11:21:13
1class Solution {
2    public boolean isHappy(int n) {
3        int slow = n;
4        int fast = n;
5        while (fast != 1) {
6            slow = nextSum(slow);
7            fast = nextSum(nextSum(fast));
8            if (fast == 1) {
9                return true;
10            }
11            if (slow == fast) {
12                return false;
13            }
14        }
15        return true;
16    }
17
18    private int nextSum(int x) {
19        int sum = 0;
20        while (x > 0) {
21            int d = x % 10;
22            sum += d * d;
23            x /= 10;
24        }
25        return sum;
26    }
27}