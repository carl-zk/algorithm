package com.poj;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

/**
 *
 * http://poj.org/problem?id=3723
 *
 * @author carl
 * @date 12/27/26 2:54 PM
 */
public class Conscription {

	static int[] P;

	static int[] sz;

	static PriorityQueue<int[]> pque = new PriorityQueue<>((a, b) -> b[0] - a[0]);

	static void main() throws IOException {
		BufferedReader br = new BufferedReader(
				new InputStreamReader(System.in)
		);

		StringTokenizer st = new StringTokenizer(br.readLine());

		int cases = Integer.parseInt(st.nextToken());

		while (cases-- > 0) {
			st = new StringTokenizer(br.readLine());
			int N = Integer.parseInt(st.nextToken());
			int M = Integer.parseInt(st.nextToken());
			int R = Integer.parseInt(st.nextToken());

			P = new int[N + M];
			sz = new int[P.length];
			pque.clear();

			for (int i = 0; i < P.length; i++) {
				P[i] = i;
				sz[i] = 1;
			}

			for (int i = 0; i < R; i++) {
				st = new StringTokenizer(br.readLine());
				int x = Integer.parseInt(st.nextToken());
				int y = Integer.parseInt(st.nextToken()) + N;
				int d = Integer.parseInt(st.nextToken());
				pque.add(new int[] {d, x, y});
			}

			int total = 0;
			while (!pque.isEmpty()) {
				int[] p = pque.poll();
				int d = p[0], x = p[1], y = p[2];
				if (unite(x, y, d)) {
					total += d;
				}
			}

			System.out.println(10000 * P.length - total);
		}
	}

	static int find(int x) {
		if (P[x] != x) {
			P[x] = find(P[x]);
		}
		return P[x];
	}

	static boolean unite(int x, int y, int w) {
		int p = find(x), q = find(y);
		if (p == q) {
			return false;
		}
		if (sz[p] > sz[q]) {
			P[q] = p;
			sz[p] += sz[q];
		}
		else {
			P[p] = q;
			sz[q] += sz[p];
		}
		return true;
	}
}