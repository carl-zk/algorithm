package com.leetcode.seventyhundredfifty;

/**
 *
 * @author carl
 * @date 12/30/26 8:29 PM
 */
public class ContainVirus {
	final int[] dires = {-1, 0, 1, 0, -1};

	public int[][] colorBorder(int[][] grid, int row, int col, int color) {
		if (grid[row][col] == color) {
			return grid;
		}
		int old = grid[row][col];
		fill(row, col, grid, -1);
		for (int i = 1; i < grid.length - 1; i++) {
			for (int j = 1; j < grid[0].length - 1; j++) {
				if (grid[i][j] == -1 && inner(i, j, grid)) {
					grid[i][j] = -2;
				}
			}
		}


		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[0].length; j++) {
				if (grid[i][j] == -1) {
					grid[i][j] = color;
				}
				else if (grid[i][j] == -2) {
					grid[i][j] = old;
				}
			}
		}
		return grid;
	}

	void fill(int i, int j, int[][] G, int c) {
		int old = G[i][j];
		G[i][j] = c;
		for (int k = 0; k < 4; k++) {
			int ni = i + dires[k], nj = j + dires[k + 1];
			if (ni < 0 || ni >= G.length || nj < 0 || nj >= G[0].length || G[ni][nj] != old) {
				continue;
			}
			fill(ni, nj, G, c);
		}
	}

	boolean inner(int i, int j, int[][] G) {
		for (int k = 0; k < 4; k++) {
			int ni = i + dires[k], nj = j + dires[k + 1];
			if (G[ni][nj] > 0) {
				return false;
			}
		}
		return true;
	}
}