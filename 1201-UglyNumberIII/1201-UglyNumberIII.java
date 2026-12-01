// Last updated: 01/12/2026, 14:24:11
1class Solution {
2    public int nthUglyNumber(int n, int a, int b, int c) {
3        long low = 1;
4        long high = 2_000_000_000L;
5
6        long ab = lcm(a, b);
7        long bc = lcm(b, c);
8        long ac = lcm(a, c);
9        long abc = lcm(ab, c);
10
11        while (low < high) {
12            long mid = low + (high - low) / 2;
13            long count = (mid / a) + (mid / b) + (mid / c)
14                       - (mid / ab) - (mid / bc) - (mid / ac)
15                       + (mid / abc);
16
17            if (count < n) {
18                low = mid + 1;
19            } else {
20                high = mid;
21            }
22        }
23
24        return (int) low;
25    }
26
27    private long gcd(long x, long y) {
28        while (y != 0) {
29            long temp = y;
30            y = x % y;
31            x = temp;
32        }
33        return x;
34    }
35
36    private long lcm(long x, long y) {
37        return (x / gcd(x, y)) * y;
38    }
39}