package com.programe.design.challenging;

import static java.lang.IO.println;

/**
 *
 * @author carl
 * @date 12/18/26 8:45 PM
 */
public class BestCowLine {

	/**
	 * options:
	 * a. rm one char at head
	 * b. rm one char at tail
	 *
	 * to create a smallest lexicographic order string
	 *
	 * @param str
	 * @return
	 */
	public static String lexicographic(char[] str) {
		char[] target = new char[str.length];
		for (int l = 0, r = str.length - 1, k = 0; l <= r; ) {
			int p = l, q = r;
			boolean left = true;
			while (p <= q) {
				if (str[p] == str[q]) {
					p++;
					q--;
				}
				else {
					if (str[p] < str[q]) {
						p++;
					}
					else {
						q--;
						left = false;
					}
					break;
				}
			}
			while (left && l < p) {
				target[k++] = str[l++];
			}
			while (!left && r > q) {
				target[k++] = str[r--];
			}
		}
		return new String(target);
	}

	static void main() {
		String s = BestCowLine.lexicographic("acdbcb".toCharArray());
		println(s);
	}
}