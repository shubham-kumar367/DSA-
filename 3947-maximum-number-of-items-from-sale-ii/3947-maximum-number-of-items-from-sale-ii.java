import java.util.Arrays;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // divisibleCount[f] = number of item types whose factor is divisible by f
        int[] divisibleCount = new int[n + 1];
        for (int factor = 1; factor <= n; factor++) {
            for (int multiple = factor; multiple <= n; multiple += factor) {
                divisibleCount[factor] += freq[multiple];
            }
        }

        // [price, number of boosted copies]
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            arr[i][0] = items[i][1];
            arr[i][1] = divisibleCount[factor] - 1; // Exclude this item itself.
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        long remaining = budget;
        long answer = 0;
        long cheapestPrice = arr[0][0];

        for (int[] item : arr) {
            long price = item[0];
            long boostedCopies = item[1];

            if (price > 2L * cheapestPrice) {
                break;
            }
            if (boostedCopies == 0) {
                continue;
            }

            long buy = Math.min(boostedCopies, remaining / price);
            answer += 2 * buy;
            remaining -= buy * price;

            if (buy < boostedCopies) {
                break;
            }
        }

        answer += remaining / cheapestPrice;
        return (int) answer;
    }
}