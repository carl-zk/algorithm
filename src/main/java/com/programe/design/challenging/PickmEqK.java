package com.programe.design.challenging;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author carl
 * @date 12/15/26 8:56 PM
 */
public class PickmEqK {

	/**
	 * verify if pick some numbers from arr, the sum equals k
	 *
	 *  1 <= arr.length <= 20
	 *  -10^8 <= arr[i] <= 10^8
	 *  -10^8 <= k <= 10^8
	 *
	 * @param arr
	 * @param k
	 * @return
	 */
	public static boolean solve(int[] arr, int k) {
		Arrays.sort(arr);
		return solve(0, arr, k, new HashMap<>());
	}

	static boolean solve(int i, int[] arr, int remain, HashMap<Map.Entry<Integer, Integer>, Boolean> map) {
		if (remain == 0) {
			return true;
		}
		if (i == arr.length || arr[i] > remain) {
			return false;
		}
		if (map.containsKey(Map.entry(i, remain))) {
			return map.get(Map.entry(i, remain));
		}
		boolean res = solve(i + 1, arr, remain - arr[i], map) || solve(i + 1, arr, remain, map);
		map.put(Map.entry(i, remain), res);
		return res;
	}


	static void main() {
		System.out.println(PickmEqK.solve(new int[] {1, 2, 4, 7}, 13));
	}
}