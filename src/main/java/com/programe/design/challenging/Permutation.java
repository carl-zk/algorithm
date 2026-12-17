package com.programe.design.challenging;

import java.util.Arrays;

import static java.lang.IO.println;

/**
 *
 * @author carl
 * @date 12/17/26 10:59 PM
 */
public class Permutation {

	public static void solve(int[] arr) {
		solve(0, arr);
	}

	private static void solve(int index, int[] arr) {
		if (index == arr.length) {
			println(Arrays.toString(arr));
			return;
		}
		for (int i = index; i < arr.length; i++) {
			swap(index, i, arr);
			solve(index + 1, arr);
			swap(index, i, arr);
		}
	}

	private static void swap(int index1, int index2, int[] arr) {
		int temp = arr[index1];
		arr[index1] = arr[index2];
		arr[index2] = temp;
	}

	static void main() {
		int[] arr = {1, 2, 3};
		solve(0, arr);
	}
}