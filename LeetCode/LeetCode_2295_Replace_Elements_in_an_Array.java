package LeetCode;/*
 *
 * https://leetcode.com/problems/replace-elements-in-an-array/
 *
 * # LC. 2295. Replace Elements in an Array
 *
 *   Q. You are given a 0-indexed array nums that consists of n distinct positive integers. Apply m operations to this
 *      array, where in the ith operation you replace the number operations[i][0] with operations[i][1].
 *
 *      It is guaranteed that in the ith operation:
 *        ◦ operations[i][0] exists in nums.
 *        ◦ operations[i][1] does not exist in nums.
 *
 *      Return the array obtained after applying all the operations.
 *
 *    Ex.
 *      Input : nums = [1, 2, 4, 6],
 *              operations = [[1, 3], [4, 7], [6, 1]]
 *      Output: [3, 2, 7, 1]
 *      Explanation: We perform the following operations on nums:
 *                   - Replace the number 1 with 3. nums becomes [3,2,4,6].
 *                   - Replace the number 4 with 7. nums becomes [3,2,7,6].
 *                   - Replace the number 6 with 1. nums becomes [3,2,7,1].
 *                   We return the final array [3,2,7,1].
 *
 *  Constraints:
 *        ◦ n == nums.length
 *        ◦ m == operations.length
 *        ◦ 1 <= n, m <= 10⁵
 *        ◦ All the values of nums are distinct.
 *        ◦ operations[i].length == 2
 *        ◦ 1 <= nums[i], operations[i][0], operations[i][1] <= 10⁶
 *        ◦ operations[i][0] will exist in nums when applying the ith operation.
 *        ◦ operations[i][1] will not exist in nums when applying the ith operation.
 */

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class LeetCode_2295_Replace_Elements_in_an_Array {

    /// main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("nums[]: ");
        String[] s = sc.nextLine().split(" ");

        int n = s.length;
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(s[i]);
        }

        System.out.println("number of Operations: ");
        n = sc.nextInt();
        int[][] operations = new int[n][2];

        System.out.println("Operations[]: ");
        for (int i = 0; i < n; i++) {
            operations[i][0] = sc.nextInt();
            operations[i][1] = sc.nextInt();
        }

        System.out.println("After applying all operations: ");
        System.out.println(Arrays.toString(arrayChange(nums, operations)));
    }

    /// Solution
    static int[] arrayChange(int[] nums, int[][] operations) {
        // potd.code.hub
        int n = nums.length;
        int[] res = new int[n];
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
            res[i] = nums[i];
        }

        for (int[] operation : operations) {
            int oldVal = operation[0];
            int newVal = operation[1];
            int idx = map.get(oldVal);

            res[idx] = newVal;
            map.put(newVal, idx);
        }

        return res;
    }
}
