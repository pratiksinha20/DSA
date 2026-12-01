int[] dp = new int[budget + 1];
        // dp[i] = max copies achievable with budget i
        Arrays.sort(items, Comparator.comparingInt(a -> a[1]));

/**
 * LeetCode 3947 - Maximum Number of Items From Sale II
 *
 * Problem:
 * Given items[i] = [factor, price] and a budget, you can buy items.
 * If factor_x divides factor_y, buying one copy of item_x gives one free copy of item_y.
 * Return the maximum total number of copies (purchased + free) you can obtain.
 */
public class MaximumItemsFromSaleII {

    public int maximumItems(int[][] items, int budget) {
        int n = items.length;

        // Sort items by price ascending for greedy purchase
import java.util.*;