// Last updated: 05/12/2026, 20:22:18
1class Solution {
2    public String resultingString(String s) {
3        StringBuilder sb = new StringBuilder();
4        for (int i = 0; i < s.length(); i++) {
5            char c = s.charAt(i);
6            int len = sb.length();
7            if (len > 0 && isConsecutive(sb.charAt(len - 1), c)) {
8                sb.deleteCharAt(len - 1);
9            } else {
10                sb.append(c);
11            }
12        }
13        return sb.toString();
14    }
15
16    private boolean isConsecutive(char a, char b) {
17        int diff = Math.abs(a - b);
18        return diff == 1 || diff == 25;
19    }
20}