// Last updated: 08/12/2026, 20:18:03
1class Solution {
2    public int minimumAverageDifference(int[] nums) {
3        int n = nums.length;
4        long totalSum = 0;
5        for (int num : nums) {
6            totalSum += num;
7        }
8        long prefixSum = 0;
9        long minDiff = Long.MAX_VALUE;
10        int bestIdx = 0;
11        for (int i = 0; i < n; i++) {
12            prefixSum += nums[i];
13            long leftAvg = prefixSum / (i + 1);
14            int rightCount = n - i - 1;
15            long rightAvg = (rightCount == 0) ? 0 : (totalSum - prefixSum) / rightCount;
16            long diff = Math.abs(leftAvg - rightAvg);
17            if (diff < minDiff) {
18                minDiff = diff;
19                bestIdx = i;
20            }
21        }
22        return bestIdx;
23    }
24}