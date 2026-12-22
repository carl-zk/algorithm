package com.programe.design.challenging;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 *
 * @author carl
 * @date 12/21/26 7:36 PM
 */
public class Heap {
	int[] arr;

	int sz;

	public Heap() {
		arr = new int[100]; sz = 0;
	}

	public void push(int v) {
		int i = sz++; while (i > 0) {
			int p = (i - 1) >>> 1; if (arr[p] < v) {
				break;
			} arr[i] = arr[p]; i = p;
		} arr[i] = v;
	}

	public int pop() {
		int ret = arr[0], x = arr[--sz]; int i = 0; while (i * 2 + 1 < sz) {
			int l = i * 2 + 1, r = i * 2 + 2; if (r < sz && arr[r] < arr[l]) {l = r;} if (arr[l] > x) {
				break;
			} arr[i] = arr[l]; i = l;
		} arr[i] = x; return ret;
	}

	/**
	 * 最少加几次油
	 *
	 * @param dis 下个加油站的距离
	 * @param cs 能加多少油
	 * @param p 初始油
	 * @param L 目标距离
	 * @return
	 */
	public int expedition(int[] dis, int[] cs, int p, int L) {
		int ans = 0, maxTo = p;
		PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
		for (int i = 0; i <= dis.length && maxTo < L; i++) {
			while ((i < dis.length && maxTo < dis[i] || i == dis.length && maxTo < L) && !pq.isEmpty()) {
				maxTo += pq.poll();
				ans++;
			}
			if (maxTo >= L) {
				return ans;
			}
			if (i == dis.length || maxTo < dis[i]) {
				return -1;
			}
			pq.add(cs[i]);
		}
		return ans;
	}
}