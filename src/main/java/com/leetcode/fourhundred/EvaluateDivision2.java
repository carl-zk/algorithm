package com.leetcode.fourhundred;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 *
 * @author carl
 * @date 12/22/26 11:32 PM
 */
public class EvaluateDivision2 {

	public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
		AtomicInteger seq = new AtomicInteger(0);
		Map<String, Integer> idx = new HashMap<>();
		for (List<String> eq : equations) {
			idx.computeIfAbsent(eq.get(0), _ -> seq.getAndIncrement());
			idx.computeIfAbsent(eq.get(1), _ -> seq.getAndIncrement());
		}

		int[] P = new int[idx.size()];
		double[] d = new double[idx.size()];

		for (int i = 0; i < idx.size(); i++) {
			P[i] = i;
			d[i] = 1f;
		}
		int i = 0;
		for (List<String> eq : equations) {
			int x = idx.get(eq.get(0));
			int y = idx.get(eq.get(1));
			union(x, y, values[i++], P, d);
		}

		double[] ans = new double[queries.size()];
		i = 0;

		for (List<String> q : queries) {
			int x = idx.getOrDefault(q.get(0), -1), y = idx.getOrDefault(q.get(1), -1);
			if (x == -1 || y == -1) {
				ans[i++] = -1.0;
				continue;
			}
			int px = find(x, P, d), py = find(y, P, d);
			if (px != py) {
				ans[i++] = -1.0;
			}
			else {
				ans[i++] = d[y] / d[x];
			}
		}
		return ans;
	}

	void union(int x, int y, double val, int[] P, double[] d) {
		int px = find(x, P, d), py = find(y, P, d);
		P[py] = px;
		d[py] = d[x] / d[y] * val;
	}

	int find(int x, int[] P, double[] d) {
		if (P[x] != x) {
			int p = P[x];
			P[x] = find(P[x], P, d);
			d[x] = d[p] * d[x];
		}
		return P[x];
	}
}