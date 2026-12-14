package com.dp;
/*
2088. Count Fertile Pyramids in a Land

A farmer has a rectangular grid of land with m rows and n columns that can be divided into unit cells.
Each cell is either fertile (represented by a 1) or barren (represented by a 0). All cells outside the grid are
considered barren.

A pyramidal plot of land can be defined as a set of cells with the following criteria:

The number of cells in the set has to be greater than 1 and all cells must be fertile.
The apex of a pyramid is the topmost cell of the pyramid. The height of a pyramid is the number of rows it covers.
Let (r, c) be the apex of the pyramid, and its height be h. Then, the plot comprises of cells (i, j) where
r <= i <= r + h - 1 and c - (i - r) <= j <= c + (i - r).
An inverse pyramidal plot of land can be defined as a set of cells with similar criteria:

The number of cells in the set has to be greater than 1 and all cells must be fertile.
The apex of an inverse pyramid is the bottommost cell of the inverse pyramid. The height of an inverse pyramid is
the number of rows it covers. Let (r, c) be the apex of the pyramid, and its height be h. Then, the plot comprises of
cells (i, j) where r - h + 1 <= i <= r and c - (r - i) <= j <= c + (r - i).
Some examples of valid and invalid pyramidal (and inverse pyramidal) plots are shown below. Black cells indicate
fertile cells.

Example 1:
Input: grid = [[0,1,1,0],[1,1,1,1]]
Output: 2
Explanation: The 2 possible pyramidal plots are shown in blue and red respectively.
There are no inverse pyramidal plots in this grid.
Hence total number of pyramidal and inverse pyramidal plots is 2 + 0 = 2.


TC : o(mn)
SC: o(mn)
 */
public class CountFertilePyramidsInALand {

    public static void main(String[] args) {
        System.out.println(new CountFertilePyramidsInALand().countPyramids(
                new int[][]{{0,1,1,0},{1,1,1,1}}
        ));
    }
    public int countPyramids(int[][] grid) {
        int m = grid.length,
                n = grid[0].length;
        int[][] f = new int[m][n];
        int ans = 0;

        // Upright pyramids
        for (int i = m - 1; i >= 0; --i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    f[i][j] = -1;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    f[i][j] = 0;
                } else {
                    f[i][j] =
                            Math.min(
                                    Math.min(f[i + 1][j - 1], f[i + 1][j]),
                                    f[i + 1][j + 1]
                            ) + 1;
                    ans += f[i][j];
                }
            }
        }

        // Inverse pyramids
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    f[i][j] = -1;
                } else if (i == 0 || j == 0 || j == n - 1) {
                    f[i][j] = 0;
                } else {
                    f[i][j] =
                            Math.min(
                                    Math.min(f[i - 1][j - 1], f[i - 1][j]),
                                    f[i - 1][j + 1]
                            ) + 1;
                    ans += f[i][j];
                }
            }
        }

        return ans;
    }
}
