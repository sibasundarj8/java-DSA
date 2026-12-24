package SlidingWindow;/*
 *
 * https://www.geeksforgeeks.org/problems/longest-equal-subarray-with-at-most-k-increments/1
 *
 * # Longest Equal Subarray with K Increments
 *
 *   Q. Given an array arr[] of positive integers and an integer k, find the maximum length of a contiguous subarray
 *      whose elements can be made equal using at most k increments.
 *
 *        ◦ In one operation, you can increment any element of the array by 1.
 *        ◦ An element can be incremented multiple times, but the total number of operations must not exceed k.
 *
 *      Note: You can only increase the elements, not decrease them.
 *
 *    Ex.
 *      Input : arr[] = [2, 4, 8, 5, 9, 6], k = 6
 *      Output: 3
 *      Explanation: The subarray [8, 5, 9] can be converted into [9, 9, 9] using 5 increments. Hence, the maximum
 *                   possible length is 3.
 *
 *  Constraints:
 *        ◦ 1 ≤ arr.size() ≤ 10⁵
 *        ◦ 1 ≤ arr[i] ≤ 10⁹
 *        ◦ 0 ≤ k ≤ 10⁹
 */

import java.util.Scanner;

public class Q25_Longest_Equal_Subarray_with_K_Increments {

    /// main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("arr[]: ");
        String[] s = sc.nextLine().split(" ");

        int n = s.length;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(s[i]);
        }

        System.out.print("k: ");
        int k = sc.nextInt();

        System.out.print("""
                maximum length of a contiguous subarray whose elements can be made equal
                using at most k increments:
                """);
        System.out.println(longestEqualK(arr, k));
    }

    /// Solution
    static int longestEqualK(int[] arr, int k) {
        // potd.code.hub
        int n = arr.length;
        int first = 0;
        int last = -1;
        int[] st = new int[n];
        int l = 0;
        long sum = 0;
        int max = 0;

        for (int r = 0; r < n; r++) {
            int ele = arr[r];

            // greatest element in the stack
            while (last >= first && arr[st[last]] <= ele) {
                last--; // pop
            }

            st[++last] = r;

            // sliding the window
            sum += ele;
            int largestEle = arr[st[first]];

            while (largestEle * (r - l + 1L) - sum > k) {
                if (st[first] == l) {
                    largestEle = arr[st[++first]];
                }

                sum -= arr[l++];
            }

            // updating the answer
            max = Math.max(max, r - l + 1);
        }

        return max;
    }
}
