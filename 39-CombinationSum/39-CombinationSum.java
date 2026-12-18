// Last updated: 18/12/2026, 11:15:06
1import java.util.ArrayList;
2import java.util.Arrays;
3import java.util.List;
4
5class Solution {
6    public List<List<Integer>> combinationSum(int[] candidates, int target) {
7        Arrays.sort(candidates);
8        List<List<Integer>> result = new ArrayList<>();
9        backtrack(candidates, target, 0, new ArrayList<>(), result);
10        return result;
11    }
12
13    private void backtrack(int[] candidates, int remaining, int start, List<Integer> current, List<List<Integer>> result) {
14        if (remaining == 0) {
15            result.add(new ArrayList<>(current));
16            return;
17        }
18        for (int i = start; i < candidates.length; i++) {
19            if (candidates[i] > remaining) {
20                break;
21            }
22            current.add(candidates[i]);
23            backtrack(candidates, remaining - candidates[i], i, current, result);
24            current.remove(current.size() - 1);
25        }
26    }
27}