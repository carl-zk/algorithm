package com.programe.design.challenging;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author carl
 * @date 12/16/26 10:58 PM
 */
public class BFS {

	int[] dirs = {-1, 0, 1, 0, -1};

	/**
	 * S start
	 * G goal
	 * # wall
	 * . path
	 *
	 * @param matrix
	 */
	public int solve(char[][] matrix) {
		int[][] points = find(matrix);
		if (points[0][0] == -1 || points[1][0] == -1) {
			return -1;
		}
		return solve(points[0][0], points[0][1], matrix);
	}

	int solve(int x, int y, char[][] matrix) {
		int steps = 0;
		Queue<int[]> queue = new LinkedList<>();
		queue.offer(new int[] {x, y});
		while (!queue.isEmpty()) {
			steps++;
			for (int k = queue.size(); k > 0; k--) {
				int[] cur = queue.poll();
				matrix[cur[0]][cur[1]] = '#';
				for (int i = 0; i < 4; i++) {
					int nextX = cur[0] + dirs[i], nextY = cur[1] + dirs[i + 1];
					if (0 <= nextX && nextX < matrix.length && 0 <= nextY && nextY < matrix[0].length && matrix[nextX][nextY] != '#') {
						if (matrix[nextX][nextY] == 'G') {
							return steps;
						}
						queue.offer(new int[] {nextX, nextY});
					}
				}
			}
		}
		return -1;
	}

	private int[][] find(char[][] matrix) {
		int[][] points = {{-1, 0}, {-1, 0}};
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[0].length; j++) {
				if (matrix[i][j] == 'S') {
					points[0][0] = i;
					points[0][1] = j;
				}
				else if (matrix[i][j] == 'G') {
					points[1][0] = i;
					points[1][1] = j;
				}
			}
		}
		return points;
	}
}