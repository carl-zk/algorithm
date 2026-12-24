package com.programe.design.challenging;

import java.util.HashMap;
import java.util.Map;

import static java.lang.IO.println;

/**
 *
 * @author carl
 * @date 12/20/26 9:39 AM
 */
public class DynamicProgramming {

	public static int package01(int[] weights, int[] values, int W) {
		return solve(0, weights, values, W, new HashMap<>());
	}

	static int solve(int i, int[] weights, int[] values, int w, Map<Pair, Integer> map) {
		if (i == weights.length || w == 0) {
			return 0;
		}
		Pair pair = new Pair(i, w);
		if (map.containsKey(pair)) {
			return map.get(pair);
		}
		int ans = solve(i + 1, weights, values, w, map);
		if (weights[i] <= w) {
			ans = Math.max(ans, solve(i + 1, weights, values, w - weights[i], map) + values[i]);
		}
		map.put(pair, ans);
		return ans;
	}

	record Pair(int i, int w) {
	}

	public static int package02(int[] weights, int[] values, int W) {
		int n = weights.length;
		int[][] dp = new int[n + 1][W + 1];
		for (int i = n - 1; i >= 0; i--) {
			for (int j = 0; j <= W; j++) {
				if (j < weights[i]) {
					dp[i][j] = dp[i + 1][j];
				}
				else {
					dp[i][j] = Math.max(dp[i + 1][j], dp[i + 1][j - weights[i]] + values[i]);
				}
			}
		}
		return dp[0][W];
	}

	public static int package03(int[] weights, int[] values, int W) {
		int n = weights.length;
		int[][] dp = new int[n + 1][W + 1];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j <= W; j++) {
				if (j < weights[i]) {
					dp[i + 1][j] = dp[i][j];
				}
				else {
					dp[i + 1][j] = Math.max(dp[i][j], dp[i][j - weights[i]] + values[i]);
				}
			}
		}
		return dp[n][W];
	}

	static void main() {
		println(DynamicProgramming.package03(new int[] {2, 1, 3, 2}, new int[] {3, 2, 4, 2}, 5));
	}

	public int lcs(char[] str1, char[] str2) {
		int m = str1.length, n = str2.length;
		int[][] dp = new int[m + 1][n + 1];
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				if (str1[i] == str2[j]) {
					dp[i + 1][j + 1] = dp[i][j] + 1;
				}
				else {
					dp[i + 1][j + 1] = Math.max(dp[i + 1][j], dp[i][j + 1]);
				}
			}
		}
		return dp[m][n];
	}

	/**
	 * dp[i,j] = 从 i 种物品中取 j 个的组合个数
	 * dp[0,j] = 0
	 * dp[i,1] = i
	 * dp[i,0] = 1
	 *
	 * dp[1,j] = 1 , j <= a[i], i = 1
	 * dp[2,1] = 1 + 1 = 2
	 * dp[2,2] = 1 + 1 + 1 = 3
	 *
	 * dp[i,j] = dp[i-1][j] + dp[i-1][j-k], 1<= k <=a[i]  
	 *
	 * @param numbers
	 * @param m
	 * @return
	 */
	public int pick(int[] numbers, int m) {
		return 0;
	}

	int solve(int i, int[] numbers, int m, Map<Pair, Integer> cache) {
		if (m == 0) {
			return 1;
		}
		if (i == numbers.length) {
			return 0;
		}
		Pair pair = new Pair(i, m);
		if (cache.containsKey(pair)) {
			return cache.get(pair);
		}
		int ans = solve(i + 1, numbers, m, cache);
		for (int j = 0; j < Math.min(numbers[i], m); j++) {
			ans = Math.max(ans, solve(i + 1, numbers, m, cache));
		}
		cache.put(pair, ans);
		return ans;
	}
}