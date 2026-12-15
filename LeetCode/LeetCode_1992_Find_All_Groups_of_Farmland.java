package LeetCode;/*
 *
 * https://leetcode.com/problems/find-all-groups-of-farmland/
 *
 * LC. 1992. Find All Groups of Farmland
 *
 *   Q. You are given a 0-indexed m x n binary matrix land where a 0 represents a hectare of forested land and a 1
 *      represents a hectare of farmland.
 *
 *      To keep the land organized, there are designated rectangular areas of hectares that consist entirely of
 *      farmland. These rectangular areas are called groups. No two groups are adjacent, meaning farmland in one
 *      group is not four-directionally adjacent to another farmland in a different group.
 *
 *      land can be represented by a coordinate system where the top left corner of land is (0, 0) and the bottom
 *      right corner of land is (m-1, n-1). Find the coordinates of the top left and bottom right corner of each
 *      group of farmland. A group of farmland with a top left corner at (r1, c1) and a bottom right corner at
 *      (r2, c2) is represented by the 4-length array [r1, c1, r2, c2].
 *
 *      Return a 2D array containing the 4-length arrays described above for each group of farmland in land. If
 *      there are no groups of farmland, return an empty array. You may return the answer in any order.
 *
 *    Ex.
 *      Input : land = [[1, 0, 0],
 *                      [0, 1, 1],
 *                      [0, 1, 1]]
 *      Output: [[0, 0, 0, 0],
 *               [1, 1, 2, 2]]
 *      Explanation:
 *              The first group has a top left corner at land[0][0] and a bottom right corner at land[0][0].
 *              The second group has a top left corner at land[1][1] and a bottom right corner at land[2][2].
 *
 *  Constraints:
 *      ◦ m == land.length
 *      ◦ n == land[i].length
 *      ◦ 1 <= m, n <= 300
 *      ◦ land consists of only 0's and 1's.
 *      ◦ Groups of farmland are in rectangular shape.
 */

import java.util.Arrays;

public class LeetCode_1992_Find_All_Groups_of_Farmland {

    /// main Method
    public static void main(String[] args) {
        int[][] land = new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}};
        int[][] res = findFarmland(land);

        for (int[] row : res) {
            System.out.println(Arrays.toString(row));
        }
    }

    /// Solution
    static int[][] findFarmland(int[][] land1) {
        int n = land1.length;
        int m = land1[0].length;
        byte[][] land = new byte[n + 2][m + 2];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                land[i + 1][j + 1] = (byte) land1[i][j];
            }
        }

        long[][] par = new long[n + 2][m + 2];
        int count = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {

                if (land[i][j] == 0) {
                    continue;
                }

                int l = land[i][j - 1];
                int u = land[i - 1][j];

                if (l == 0 && u == 0) {
                    par[i][j] = ((long) i << 32) | j;
                    count++;
                } else if (l == 1) {
                    par[i][j] = par[i][j - 1];
                } else if (u == 1) {
                    par[i][j] = par[i - 1][j];
                }
            }
        }

        int[][] res = new int[count][];
        int idx = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (land[i][j] == 0) {
                    continue;
                }

                int r = land[i][j + 1];
                int d = land[i + 1][j];

                if (r == 0 && d == 0) {
                    long val = par[i][j];
                    int r1 = (int) (val >>> 32);
                    int c1 = (int) val;
                    res[idx++] = new int[]{r1 - 1, c1 - 1, i - 1, j - 1};
                }
            }
        }

        return res;
    }
}
