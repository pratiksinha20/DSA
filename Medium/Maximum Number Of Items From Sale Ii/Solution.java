int[][] sortedItems = new int[n][2];
            if (freq[f] == 0) continue;
            for (int m = f; m <= n; m += f) {
                divCount[f] += freq[m];
            }
        }
        for (int f = 1; f <= n; f++) {

        int[] divCount = new int[n + 1];
            minPrice = Math.min(minPrice, item[1]);
        }

        for (int[] item : items) {
            freq[item[0]]++;
        int minPrice = Integer.MAX_VALUE;
        int n = items.length;
        int[] freq = new int[n + 1];
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {