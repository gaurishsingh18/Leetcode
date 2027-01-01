// Last updated: 01/01/2027, 21:16:17
1class Solution {
2    public int numJewelsInStones(String jewels, String stones) {
3        boolean[] isJewel = new boolean[128];
4        for (int i = 0; i < jewels.length(); i++) {
5            isJewel[jewels.charAt(i)] = true;
6        }
7        int count = 0;
8        for (int i = 0; i < stones.length(); i++) {
9            if (isJewel[stones.charAt(i)]) {
10                count++;
11            }
12        }
13        return count;
14    }
15}