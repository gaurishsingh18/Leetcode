// Last updated: 24/12/2026, 20:34:27
1class Solution {
2    public int[] transformArray(int[] nums) {
3        int evenCount = 0;
4        for (int num : nums) {
5            if (num % 2 == 0) {
6                evenCount++;
7            }
8        }
9        int[] result = new int[nums.length];
10        for (int i = evenCount; i < result.length; i++) {
11            result[i] = 1;
12        }
13        return result;
14    }
15}