package com.programe.design.challenging;

import java.util.PriorityQueue;

import static java.lang.IO.println;

/**
 *
 * @author carl
 * @date 12/20/26 9:23 AM
 */
public class FenceRepair {

	public static int solve(int[] arr) {
		int ans = 0;
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		for (int i = 0; i < arr.length; i++) {
			pq.add(arr[i]);
		}
		while (pq.size() > 1) {
			int first = pq.poll();
			int second = pq.poll();
			ans += first + second;
			pq.add(first + second);
		}
		return ans;
	}

	static void main() {
		println(FenceRepair.solve(new int[] {8, 5, 8}));
	}
}