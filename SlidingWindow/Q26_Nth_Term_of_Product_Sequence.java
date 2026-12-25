package SlidingWindow;/*
 *
 * https://www.geeksforgeeks.org/problems/nth-term-in-product-of-previous-k-terms-series/1
 *
 * # Nth Term of Product Sequence
 *
 *   Q. Given an integer n and an array arr[] of size k, representing the first k terms of a sequence, find the term
 *      F(n). Each subsequent term is defined as the product of the previous k terms.
 *      The sequence is defined as follows:
 *        ◦ F(i) = arr[i], for 0 ≤ i < k.
 *        ◦ F(i) = F(i - 1) × F(i - 2) × ... × F(i - k), for i ≥ k.
 *
 *      Here, F(i) represents the term at index i. Since the answer can be very large, return it modulo 109 + 7.
 *
 *      Note: The sequence follows zero-based indexing.
 *
 *    Ex.
 *      Input : n = 5,
 *              arr[] = [1, 2, 3]
 *      Output: 648
 *      Explanation: Each term is the product of the previous three terms. The sequence is [1, 2, 3, 6, 36, 648].
 *                   Therefore, F5 = 648.
 *
 *  Constraints:
 *        ◦ 2 ≤ n, arr.size() ≤ 10⁵
 *        ◦ 1 ≤ arr[i] ≤ 10⁹
 *        ◦ n ≥ arr.size()
 */

import java.util.Scanner;

public class Q26_Nth_Term_of_Product_Sequence {

    /// main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.print("arr[]: ");
        String[] s = sc.nextLine().split(" ");

        int k = s.length;
        int[] arr = new int[k];
        for (int i = 0; i < k; i++) {
            arr[i] = Integer.parseInt(s[i]);
        }

        System.out.println("f(i): " + findNthTerm(n, arr));
    }

    /// Solution
    private static final long MOD = (long) (1e9 + 7);

    static int findNthTerm(int n, int[] arr) {
        // potd.code.hub
        int k = arr.length;
        int m = k + 1;
        int tail = 0;
        int head = -1;
        long[] q = new long[m];
        long mul = 1L;

        for (int ele : arr) {
            mul = (mul * ele) % MOD;
            q[++head] = ele;
        }

        q[++head] = mul;

        for (int i = k; i < n; i++) {
            mul = (mul * modInv(q[tail], MOD - 2)) % MOD;
            mul = (mul * q[head]) % MOD;

            head = (head + 1) % m;
            tail = (tail + 1) % m;

            q[head] = mul;
        }

        return (int) mul;
    }

    private static long modInv(long x, long p) {
        // base case
        if (p == 0) return 1;

        // recursive work
        long half = modInv(x, p >> 1);

        // self work
        half = (half * half) % MOD;
        return ((p & 1) == 1) ? (half * x) % MOD : half;
    }
}
