package com.programe.design.challenging;

/**
 *
 * @author carl
 * @date 12/21/26 9:36 PM
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * poj
 */
public class Main {

	static int[] P, d, sz;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(
				new InputStreamReader(System.in)
		);

		// 第一行：n K
		StringTokenizer st = new StringTokenizer(br.readLine());

		int n = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());

		int ans = 0;
		P = new int[n + 1]; // parent[i]
		/**
		 * d[i] = 0 : same species
		 *        1 : parent[i] eats i
		 *        2 : i eats parent[i]
		 */
		d = new int[n + 1]; // d[x] = (type[parent[x]] - type[x]) mod 3

		sz = new int[n + 1];

		for (int i = 0; i < P.length; i++) {
			P[i] = i;
			d[i] = 0;
			sz[i] = 1;
		}

		// 接下来 K 行
		for (int i = 0; i < K; i++) {
			st = new StringTokenizer(br.readLine());

			int D = Integer.parseInt(st.nextToken());
			int x = Integer.parseInt(st.nextToken());
			int y = Integer.parseInt(st.nextToken());

			if (x < 1 || x > n || y < 1 || y > n || D == 2 && x == y) {
				ans++;
				continue;
			}

			int px = find(x), py = find(y);
			int expection = D - 1;

			if (px == py) {
				if (relation(x, y) != expection) {
					ans++;
				}
			}
			else {
				union(x, y, expection);
			}
		}
		System.out.println(ans);
	}

	private static int relation(int x, int y) {
		return Math.floorMod(d[y] - d[x], 3);
	}

	/**
	 * find parent/root of x
	 *
	 * @param x
	 * @return
	 */
	static int find(int x) {
		if (P[x] != x) {
			int p = P[x];
			P[x] = find(P[x]);
			d[x] = (d[x] + d[p]) % 3;
		}
		return P[x];
	}

	static void union(int x, int y, int t) {
		int px = find(x), py = find(y);
		if (sz[px] > sz[py]) {
			P[py] = px;
			sz[px] += sz[py];
			d[py] = Math.floorMod(d[x] - d[y] + t, 3);
		}
		else {
			P[px] = py;
			sz[py] += sz[px];
			d[px] = Math.floorMod(d[y] - d[x] - t, 3);
		}
	}

}