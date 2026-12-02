package LeetCode;/*
 *
 * https://leetcode.com/problems/smallest-string-with-swaps/
 *
 * # LC. 1202. Smallest String With Swaps
 *
 *   Q. You are given a string s, and an array of pairs of indices in the string pairs where pairs[i] = [a, b] indicates
 *      2 indices(0-indexed) of the string.
 *
 *      You can swap the characters at any pair of indices in the given pairs any number of times.
 *
 *      Return the lexicographically smallest string that s can be changed to after using the swaps.
 *
 *    Ex.
 *      Input : s = "dcab", pairs = [[0, 3], [1, 2], [0, 2]]
 *      Output: "abcd"
 *      Explanation:
 *              Swap s[0] and s[3], s = "bcad"
 *              Swap s[0] and s[2], s = "acbd"
 *              Swap s[1] and s[2], s = "abcd"
 *
 *  Constraints:
 *        ◦ 1 <= s.length <= 10⁵
 *        ◦ 0 <= pairs.length <= 10⁵
 *        ◦ 0 <= pairs[i][0], pairs[i][1] < s.length
 *        ◦ s only contains lower case English letters.
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LeetCode_1202_Smallest_String_With_Swaps {

    /// main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("s: ");
        String s = sc.next();

        System.out.print("number of pairs: ");
        int n = sc.nextInt();
        List<List<Integer>> pairs = new ArrayList<>();

        System.out.println("pairs: ");
        for (int i = 0; i < n; i++) {
            pairs.add(List.of(sc.nextInt(), sc.nextInt()));
        }

        System.out.println("Smallest string after swapping: ");
        System.out.println(smallestStringWithSwaps(s, pairs));
    }

    /// Solution
    static String smallestStringWithSwaps(String s1, List<List<Integer>> pairs) {
        // potd.code.hub
        int n = s1.length();
        char[] s = s1.toCharArray();
        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1), parent, size);
        }

        int[][] freq = new int[n][];

        for (int i = 0; i < n; i++) {
            int pi = find(i, parent);

            if (size[pi] > 1) {
                if (freq[pi] == null) {
                    freq[pi] = new int[26];
                }

                freq[pi][s[i] - 'a']++;
            }
        }

        for (int i = 0; i < n; i++) {
            int pi = parent[i];

            if (size[pi] > 1) {
                int j = 0;

                while (freq[pi][j] == 0) {
                    j++;
                }

                s[i] = (char) (j + 'a');
                freq[pi][j]--;
            }
        }

        return String.valueOf(s);
    }

    private static int find(int x, int[] parent) {
        if (x == parent[x]) return x;
        return parent[x] = find(parent[x], parent);
    }

    private static void union(int x, int y, int[] parent, int[] size) {
        int px = find(x, parent);
        int py = find(y, parent);

        if (px == py) return;

        if (size[px] <= size[py]) {
            parent[px] = py;
            size[py] += size[px];
        } else {
            parent[py] = px;
            size[px] += size[py];
        }
    }
}
