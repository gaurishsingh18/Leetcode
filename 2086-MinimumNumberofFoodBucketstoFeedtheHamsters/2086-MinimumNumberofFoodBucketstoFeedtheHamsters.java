// Last updated: 07/12/2026, 20:40:52
1class Solution {
2    public int minimumBuckets(String hamsters) {
3        int n = hamsters.length();
4        int buckets = 0;
5
6        for (int i = 0; i < n; i++) {
7            if (hamsters.charAt(i) == 'H') {
8                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
9                    buckets++;
10                    i += 2;
11                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
12                    buckets++;
13                } else {
14                    return -1;
15                }
16            }
17        }
18        return buckets;
19    }
20}