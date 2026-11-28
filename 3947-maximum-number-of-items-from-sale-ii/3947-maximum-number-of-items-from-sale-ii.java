
import java.util.Arrays;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int maxFactor = 0;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
        }

        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        for (int i = 1; i <= maxFactor; i++) {
            if (freq[i] == 0) continue;

            for (int j = 2 * i; j <= maxFactor; j += i) {
                freq[i] += freq[j];
            }
        }

        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long minPrice = items[0][1];
        long ans = 0;
        long remaining = budget;

        for (int[] item : items) {
            long price = item[1];

            if (price > 2 * minPrice) break;

            long offers = freq[item[0]] - 1;
            long take = Math.min(offers, remaining / price);

            ans += take * 2;
            remaining -= take * price;
        }

        ans += remaining / minPrice;

        return (int) ans;
    }
}
