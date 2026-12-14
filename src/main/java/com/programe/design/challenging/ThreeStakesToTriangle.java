package com.programe.design.challenging;

import java.util.Arrays;

/**
 *
 * @author carl
 * @date 12/14/26 10:56 PM
 */
public class ThreeStakesToTriangle {
	int[] arr;

	public ThreeStakesToTriangle(int[] arr) {
		assert arr != null;
		this.arr = arr;
	}

	/**
	 * 最长 < 其余两个之和
	 *
	 * @return 可以组成三角形的个数
	 */
	public int canForm() {
		int count = 0;
		Arrays.sort(arr);
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				int tmpCount = 0;
				for (int k = j + 1; k < arr.length; k++) {
					if (arr[i] + arr[j] > arr[k]) {
						tmpCount++;
					}
				}
				count += tmpCount;
			}
		}
		return count;
	}

	public int canForm2() {
		int count = 0;
		Arrays.sort(arr);
		for (int i = arr.length - 1; i > 1; i--) {
			for (int j = i - 1; j > 0; j--) {
				int r = j - 1, l = 0;
				while (r >= l) {
					int mid = (r + l) >> 1;
					if (arr[mid] + arr[j] <= arr[i]) {
						l = mid + 1;
					}
					else {
						r = mid - 1;
					}
				}
				count += j - l;
			}
		}
		return count;
	}

	public int canForm3() {
		int count = 0;
		Arrays.sort(arr);
		for (int i = arr.length - 1; i > 1; i--) {
			int l = 0, r = i - 1;
			while (l < r) {
				if (arr[l] + arr[r] > arr[i]) {
					count += r - l;
					r--;
				}
				else {
					l++;
				}
			}
		}
		return count;
	}
}