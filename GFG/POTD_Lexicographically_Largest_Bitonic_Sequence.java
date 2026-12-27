package GFG;/*
 *
 * https://www.geeksforgeeks.org/problems/lexicographically-largest-bitonic-sequence--104046/1
 * 
 * # Lexicographically Largest Bitonic Sequence
 *
 *   Q. Given three integers n, l and r, construct the lexicographically largest bitonic sequence of length n such that
 *      every element lies within the range [l, r] (inclusive).
 *
 *        ◦ A bitonic sequence is a sequence that first strictly increases and then strictly decreases, with exactly one
 *          peak element.
 *
 *        ◦ Both the strictly increasing and strictly decreasing parts must contain at least two elements each, including
 *          the common peak element.
 *
 *      If no such sequence can be constructed, return [-1].
 *
 *    Ex.
 *      Input : n = 7, l = 2, r = 5
 *      Output: [2, 3, 4, 5, 4, 3, 2]
 *      Explanation: The sequence strictly increases from 2 to 5 and then strictly decreases from 5 to 2.
 *
 *  Constraints:
 *        ◦ 3 ≤ n ≤ 10⁵
 *        ◦ 1 ≤ l ≤ r
 *        ◦ r ≤ 10⁹
 */

import java.util.Arrays;
import java.util.Scanner;

public class POTD_Lexicographically_Largest_Bitonic_Sequence {

    /// main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n: ");
        int n = sc.nextInt();

        System.out.print("l: ");
        int l = sc.nextInt();

        System.out.print("r: ");
        int r = sc.nextInt();

        System.out.println("Lexicographically largest bitonic sequence: ");
        System.out.println(Arrays.toString(bitonicArray(n, l, r)));
    }

    /// Solution
    static int[] bitonicArray(int n, int l, int r) {
        // potd.code.hub
        int len = r - l + 1;
        int maxLen = (len << 1) - 1;

        if (n > maxLen) {
            return new int[]{-1};
        }

        int[] res = new int[n];
        int end = Math.max(l, l + len - n + 1);

        for (int i = n - 1; i >= 0; i--) {
            if (end <= r) res[i] = end;
            else res[i] = r - end + r;
            end++;
        }

        return res;
    }
}
