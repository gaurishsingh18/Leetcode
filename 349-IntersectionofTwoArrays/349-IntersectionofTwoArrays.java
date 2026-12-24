// Last updated: 24/12/2026, 20:36:21
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        boolean[] seen = new boolean[1001];
4        for (int num : nums1) {
5            seen[num] = true;
6        }
7        int[] temp = new int[Math.min(nums1.length, nums2.length)];
8        int count = 0;
9        for (int num : nums2) {
10            if (seen[num]) {
11                temp[count++] = num;
12                seen[num] = false;
13            }
14        }
15        int[] result = new int[count];
16        for (int i = 0; i < count; i++) {
17            result[i] = temp[i];
18        }
19        return result;
20    }
21}