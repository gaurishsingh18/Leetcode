// Last updated: 01/01/2027, 21:05:53
1public class Solution extends VersionControl {
2    public int firstBadVersion(int n) {
3        int left = 1;
4        int right = n;
5        
6        while (left < right) {
7            int mid = left + (right - left) / 2;
8            if (isBadVersion(mid)) {
9                right = mid;
10            } else {
11                left = mid + 1;
12            }
13        }
14        
15        return left;
16    }
17}