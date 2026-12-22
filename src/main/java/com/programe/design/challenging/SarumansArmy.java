package com.programe.design.challenging;

/**
 *
 * @author carl
 * @date 12/20/26 8:55 AM
 */
public class SarumansArmy {

	public static int solve(int[] points, int r) {
		int ans = 0;
		for (int i = 0, to; i < points.length; ) {
			to = points[i++] + r;
			while (i < points.length && points[i] <= to) {
				i++;
			}
			to = points[i - 1] + r;
			while (i < points.length && points[i] <= to) {
				i++;
			}
			ans++;
		}
		return ans;
	}

	static void main() {
		System.out.println(SarumansArmy.solve(new int[] {1, 7, 15, 20, 30, 50}, 10));
	}
}