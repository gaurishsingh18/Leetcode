// Last updated: 13/12/2026, 15:58:12
1class Solution {
2    public String replaceDigits(String s) {
3        char[] chars = s.toCharArray();
4        for (int i = 1; i < chars.length; i += 2) {
5            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
6        }
7        return new String(chars);
8    }
9}