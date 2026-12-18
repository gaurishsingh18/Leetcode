// Last updated: 18/12/2026, 11:16:29
1class Solution {
2    public int reverseBits(int n) {
3        int result = 0;
4        for (int i = 0; i < 32; i++) {
5            result = (result << 1) | (n & 1);
6            n >>>= 1;
7        }
8        return result;
9    }
10}