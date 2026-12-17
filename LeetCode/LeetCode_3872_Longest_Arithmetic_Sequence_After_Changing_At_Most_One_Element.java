package LeetCode;/*
 *
 * https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
 *
 * # LC. 3872. Longest Arithmetic Sequence After Changing At Most One Element
 *
 *   Q. You are given an integer array nums.
 *
 *      A subarray is arithmetic if the difference between consecutive elements in the subarray is constant.
 *
 *      You can replace at most one element in nums with any integer. Then, you select an arithmetic subarray from nums.
 *
 *      Return an integer denoting the maximum length of the arithmetic subarray you can select.
 *
 *    Ex.
 *      Input : nums = [9, 7, 5, 10, 1]
 *      Output: 5
 *      Explanation:
 *              Replace nums[3] = 10 with 3. The array becomes [9, 7, 5, 3, 1].
 *              Select the subarray [9, 7, 5, 3, 1], which is arithmetic because consecutive elements have a common
 *              difference of -2.
 *
 *  Constraints:
 *        ◦ 4 <= nums.length <= 10⁵
 *        ◦ 1 <= nums[i] <= 10⁵
 */

import java.util.Scanner;

public class LeetCode_3872_Longest_Arithmetic_Sequence_After_Changing_At_Most_One_Element {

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

        System.out.println("Maximum length of the arithmetic subarray: ");
        System.out.println(longestArithmetic(nums));
    }

    /// Solution
    static int longestArithmetic(int[] nums) {
        // potd.code.hub
        int ltr = solve(nums);

        int n = nums.length;
        int i = 0;
        int j = n - 1;

        while (i < j) {
            int temp = nums[i];
            nums[i++] = nums[j];
            nums[j--] = temp;
        }

        int rtl = solve(nums);

        return Math.max(ltr, rtl);
    }

    private static int solve(int[] nums) {
        int n = nums.length;
        int maxLen = 0;
        int prevDiff = nums[0] - nums[1];
        int start = 0;
        int i = 1;

        while (i < n - 1) {
            while (i < n - 1 && nums[i] - nums[i + 1] == prevDiff) {
                i++;
            }

            int j = i + 2;

            if (j < n && nums[i] - nums[j] == prevDiff << 1) {
                // process nxt sub-array.
                int temp = nums[i + 1];
                nums[i + 1] = (nums[j] + nums[i]) >> 1;

                while (j < n - 1 && nums[j] - nums[j + 1] == prevDiff) {
                    j++;
                }

                maxLen = Math.max(maxLen, j - start + 1);

                nums[i + 1] = temp;
            } else {
                int extra = (i < n - 1) ? 1 : 0;
                maxLen = Math.max(maxLen, i - start + 1 + extra);
            }

            if (i == n - 1) break;

            start = i;
            prevDiff = nums[i] - nums[i + 1];
            i++;
        }

        return maxLen;
    }
}
