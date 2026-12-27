// Last updated: 27/12/2026, 10:30:03
1class Solution {
2    public String trafficSignal(int timer) {
3        if (timer == 0) {
4            return "Green";
5        }
6        if (timer == 30) {
7            return "Orange";
8        }
9        if (timer > 30 && timer <= 90) {
10            return "Red";
11        }
12        return "Invalid";
13    }
14}