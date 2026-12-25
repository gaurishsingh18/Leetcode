// Last updated: 25/12/2026, 19:39:57
1class Solution {
2    public int flipLights(int n, int presses) {
3        if (presses == 0) {
4            return 1;
5        }
6        if (n == 1) {
7            return 2;
8        }
9        if (n == 2) {
10            return presses == 1 ? 3 : 4;
11        }
12        if (presses == 1) {
13            return 4;
14        }
15        return presses == 2 ? 7 : 8;
16    }
17}