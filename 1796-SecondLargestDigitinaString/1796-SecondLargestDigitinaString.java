// Last updated: 02/01/2027, 23:06:26
1class Solution {
2    public int secondHighest(String s) {
3        int first = -1;
4        int second = -1;
5
6        for (int i = 0; i < s.length(); i++) {
7            char c = s.charAt(i);
8            if (c >= '0' && c <= '9') {
9                int digit = c - '0';
10                if (digit > first) {
11                    second = first;
12                    first = digit;
13                } else if (digit < first && digit > second) {
14                    second = digit;
15                }
16            }
17        }
18
19        return second;
20    }
21}