// Last updated: 19/12/2026, 21:25:18
1class Solution {
2    public boolean isPrefixString(String s, String[] words) {
3        int i = 0;
4        for (String word : words) {
5            if (s.startsWith(word, i)) {
6                i += word.length();
7                if (i == s.length()) {
8                    return true;
9                }
10            } else {
11                return false;
12            }
13        }
14        return false;
15    }
16}