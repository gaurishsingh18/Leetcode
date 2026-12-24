// Last updated: 24/12/2026, 20:32:45
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if (s.length() != t.length()) {
4            return false;
5        }
6        int[] counts = new int[26];
7        for (int i = 0; i < s.length(); i++) {
8            counts[s.charAt(i) - 'a']++;
9            counts[t.charAt(i) - 'a']--;
10        }
11        for (int count : counts) {
12            if (count != 0) {
13                return false;
14            }
15        }
16        return true;
17    }
18}