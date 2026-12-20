// Last updated: 20/12/2026, 20:37:35
1class Solution {
2    public boolean isIsomorphic(String s, String t) {
3        int[] lastS = new int[256];
4        int[] lastT = new int[256];
5        for (int i = 0; i < s.length(); i++) {
6            char c1 = s.charAt(i);
7            char c2 = t.charAt(i);
8            if (lastS[c1] != lastT[c2]) {
9                return false;
10            }
11            lastS[c1] = i + 1;
12            lastT[c2] = i + 1;
13        }
14        return true;
15    }
16}