// Last updated: 23/12/2026, 12:32:48
1class Solution {
2    public long appealSum(String s) {
3        int[] lastPos = new int[26];
4        Arrays.fill(lastPos, -1);
5        long total = 0;
6        long curr = 0;
7        for (int i = 0; i < s.length(); i++) {
8            int idx = s.charAt(i) - 'a';
9            curr += i - lastPos[idx];
10            total += curr;
11            lastPos[idx] = i;
12        }
13        return total;
14    }
15}