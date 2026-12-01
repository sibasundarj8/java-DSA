package LeetCode;/*
 *
 * https://leetcode.com/problems/ugly-number-iii/
 *
 * # LC. 1201. Ugly Number III
 *
 *   Q. An ugly number is a positive integer that is divisible by a, b, or c.
 *
 *      Given four integers n, a, b, and c, return the nth ugly number.
 *
 *    Ex.
 *      Input : n = 3, a = 2, b = 3, c = 5
 *      Output: 4
 *      Explanation: The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3rd is 4.
 *
 *  Constraints:
 *        ◦ 1 <= n, a, b, c <= 10⁹
 *        ◦ 1 <= a * b * c <= 10¹⁸
 *        ◦ It is guaranteed that the result will be in range [1, 2 * 10⁹].
 */

import java.util.Scanner;

public class LeetCode_1201_Ugly_Number_III {

    /// main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n: ");
        int n = sc.nextInt();

        System.out.print("a: ");
        int a = sc.nextInt();

        System.out.print("b: ");
        int b = sc.nextInt();

        System.out.print("c: ");
        int c = sc.nextInt();

        System.out.print(n + "th ugly number: ");
        System.out.println(nthUglyNumber(n, a, b, c));
    }

    /// Solution
    static int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long low = Math.min(a, Math.min(b, c));
        long high = n * low;

        // binary search
        while (low <= high) {
            long mid = low + ((high - low) >> 1);

            if (pos(mid, a, b, c, ab, bc, ac, abc) < n) low = mid + 1;
            else high = mid - 1;
        }

        return (int) low;
    }

    private static long pos(long x, long a, long b, long c, long ab, long bc, long ac, long abc) {
        return x/a + x/b + x/c - x/ab - x/bc - x/ac + x/abc;
    }

    private static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    private static long lcm(long a, long b) {
        return Math.abs(a / gcd(a, b) * b);
    }
}
