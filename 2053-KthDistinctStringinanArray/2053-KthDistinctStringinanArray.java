// Last updated: 30/12/2026, 19:15:37
1class Solution {
2    public String kthDistinct(String[] arr, int k) {
3        Map<String, Integer> freq = new HashMap<>();
4        for (String s : arr) {
5            freq.put(s, freq.getOrDefault(s, 0) + 1);
6        }
7        for (String s : arr) {
8            if (freq.get(s) == 1) {
9                k--;
10                if (k == 0) {
11                    return s;
12                }
13            }
14        }
15        return "";
16    }
17}