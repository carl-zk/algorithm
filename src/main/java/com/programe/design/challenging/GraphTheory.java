package com.programe.design.challenging;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 *
 * @author carl
 * @date 12/26/26 8:43 PM
 */
public class GraphTheory {
	static int max = Integer.MAX_VALUE >>> 1;

	public int secondShortestPath(int[][] graph) {
		int n = graph.length;
		int[] dist = new int[n];
		int[] dist2 = new int[n];
		PriorityQueue<int[]> pque = new PriorityQueue<>(Comparator.comparingInt(x -> x[0]));
		for (int i = 0; i < n; i++) {
			dist[i] = dist2[i] = max;
		}
		dist[0] = 0;
		pque.add(new int[] {0, 0});
		while (!pque.isEmpty()) {
			int[] cur = pque.poll();
			int d = cur[0], u = cur[1];
			if (dist2[u] < d) {
				continue;
			}
			for (int j = 0; j < n; j++) {
				if (graph[u][j] == 0) {
					continue;
				}
				int nd = graph[u][j] + d;
				if (nd < dist[j]) {
					dist2[j] = dist[j];
					dist[j] = nd;
					pque.add(new int[] {dist[j], j});
					if (dist2[j] < max) {
						pque.add(new int[] {dist2[j], j});
					}
				}
				else if (nd > dist[j] && nd < dist2[j]) {
					dist2[j] = nd;
					pque.add(new int[] {dist2[j], j});
				}
			}
		}
		return dist2[n - 1];
	}
}