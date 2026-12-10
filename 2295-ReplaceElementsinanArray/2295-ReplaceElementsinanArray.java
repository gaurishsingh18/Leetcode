// Last updated: 10/12/2026, 13:24:00
1import java.util.HashMap;
2import java.util.Map;
3
4class Solution {
5    public int[] arrayChange(int[] nums, int[][] operations) {
6        Map<Integer, Integer> indexMap = new HashMap<>();
7        for (int i = 0; i < nums.length; i++) {
8            indexMap.put(nums[i], i);
9        }
10
11        for (int[] op : operations) {
12            int oldVal = op[0];
13            int newVal = op[1];
14            int idx = indexMap.remove(oldVal);
15            nums[idx] = newVal;
16            indexMap.put(newVal, idx);
17        }
18
19        return nums;
20    }
21}