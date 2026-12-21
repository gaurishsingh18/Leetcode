// Last updated: 21/12/2026, 21:00:53
1class Solution {
2    public String winningPlayer(int x, int y) {
3        int turns = Math.min(x, y / 4);
4        return (turns % 2 == 1) ? "Alice" : "Bob";
5    }
6}