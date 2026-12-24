// Last updated: 24/12/2026, 20:35:19
1class Solution {
2    public int minimumCost(int[] nums) {
3        int firstMin = Integer.MAX_VALUE;
4        int secondMin = Integer.MAX_VALUE;
5        for (int i = 1; i < nums.length; i++) {
6            int val = nums[i];
7            if (val < firstMin) {
8                secondMin = firstMin;
9                firstMin = val;
10            } else if (val < secondMin) {
11                secondMin = val;
12            }
13        }
14        return nums[0] + firstMin + secondMin;
15    }
16}