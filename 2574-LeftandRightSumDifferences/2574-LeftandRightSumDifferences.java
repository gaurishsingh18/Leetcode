// Last updated: 01/01/2027, 21:14:15
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int n = nums.length;
4        int totalSum = 0;
5        for (int num : nums) {
6            totalSum += num;
7        }
8        int[] answer = new int[n];
9        int leftSum = 0;
10        for (int i = 0; i < n; i++) {
11            int rightSum = totalSum - leftSum - nums[i];
12            answer[i] = Math.abs(leftSum - rightSum);
13            leftSum += nums[i];
14        }
15        
16        return answer;
17    }
18}