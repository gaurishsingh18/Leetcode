// Last updated: 28/11/2026, 20:43:18
1import java.util.*;
2
3class Solution {
4    public int maximumSaleItems(int[][] items, int budget) {
5        int n = items.length;
6        int maxFactor = 0;
7        long minPrice = Long.MAX_VALUE;
8        for (int[] item : items) {
9            if (item[0] > maxFactor) {
10                maxFactor = item[0];
11            }
12            if (item[1] < minPrice) {
13                minPrice = item[1];
14            }
15        }
16
17        long[] factorCount = new long[maxFactor + 1];
18        for (int[] item : items) {
19            factorCount[item[0]]++;
20        }
21
22        long[] multiplesCount = new long[maxFactor + 1];
23        for (int f = 1; f <= maxFactor; f++) {
24            if (factorCount[f] > 0) {
25                for (int m = f; m <= maxFactor; m += f) {
26                    multiplesCount[f] += factorCount[m];
27                }
28            }
29        }
30
31        long maxBonusPrice = 2L * minPrice;
32        List<long[]> bonusBatches = new ArrayList<>();
33        for (int[] item : items) {
34            int f = item[0];
35            long price = item[1];
36            long gain = multiplesCount[f] - 1;
37            if (gain > 0 && price <= maxBonusPrice) {
38                bonusBatches.add(new long[]{price, gain});
39            }
40        }
41
42        bonusBatches.sort(Comparator.comparingLong(a -> a[0]));
43
44        long remBudget = budget;
45        long totalItems = 0;
46
47        for (long[] batch : bonusBatches) {
48            long price = batch[0];
49            long gain = batch[1];
50            long take = Math.min(gain, remBudget / price);
51            totalItems += 2L * take;
52            remBudget -= take * price;
53        }
54
55        totalItems += remBudget / minPrice;
56        return (int) totalItems;
57    }
58}