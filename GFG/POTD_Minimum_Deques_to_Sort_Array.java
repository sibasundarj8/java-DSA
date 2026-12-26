package GFG;/*
 *
 * https://www.geeksforgeeks.org/problems/minimum-deques-to-sort-an-array/1
 *
 * # Minimum Deques to Sort Array
 *
 *   Q. Given an array arr[] of distinct integers, find the minimum number of deques required to arrange the elements
 *      in increasing order.
 *        ◦ Process the elements from left to right.
 *        ◦ Each element must be inserted at either the front or the back of any existing deque, or into a new empty
 *          deque.
 *        ◦ Once inserted, an element cannot be moved or removed.
 *        ◦ After processing all elements, each deque must contain its elements in increasing order.
 *        ◦ The deques can be arranged in some order such that concatenating them gives the sorted array.
 *
 *    Ex.
 *      Input : arr[] = [3, 6, 0, 9, 5, 4]
 *      Output: 2
 *      Explanation: After inserting 3, 6, 0, 9, deque holds [0, 3, 6, 9], and 5 cannot be inserted at either end while
 *                   maintaining the increasing order. Hence, one deque is not enough. The elements can be arranged into
 *                   two deques: [0, 3] and [4, 5, 6, 9]. Concatenating them forms a sorted array. Hence, the minimum
 *                   number of deques required is 2.
 *
 *  Constraints:
 *        ◦ 1 ≤ arr.size() ≤ 10⁵
 *        ◦ 0 ≤ arr[i] ≤ 10⁹
 *        ◦ All elements of arr are distinct.
 */

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class POTD_Minimum_Deques_to_Sort_Array {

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

        System.out.println("Minimum number of deques required to arrange the elements in increasing order:");
        System.out.println(minDeques(arr));
    }

    /// Solution
    static int minDeques(int[] arr) {
        // potd.code.hub
        int n = arr.length;
        Integer[] idx = new Integer[n];

        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }

        Arrays.sort(idx, Comparator.comparingInt(i -> arr[i]));
        boolean increasing = false;
        int count = 1;

        for (int i = 1; i < n; i++) {
            if (idx[i - 1] < idx[i]) increasing = true;
            else if (increasing) {
                count++;
                increasing = false;
            }
        }

        return count;
    }
}
