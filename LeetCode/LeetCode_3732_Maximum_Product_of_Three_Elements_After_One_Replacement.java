package LeetCode;/*
 *
 * https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
 *
 * # 3732. Maximum Product of Three Elements After One Replacement
 *
 *   Q. You are given an integer array nums.
 *
 *      You must replace exactly one element in the array with any integer value in the range [-10⁵, 10⁵] (inclusive).
 *
 *      After performing this single replacement, determine the maximum possible product of any three elements at
 *      distinct indices from the modified array.
 *
 *      Return an integer denoting the maximum product achievable.
 *
 *    Ex.
 *      Input : nums = [-5, 7, 0]
 *      Output: 3500000
 *      Explanation:
 *              Replacing 0 with -105 gives the array [-5, 7, -105], which has a product (-5) * 7 * (-105) = 3500000.
 *              The maximum product is 3500000.
 *
 *  Constraints:
 *        ◦ 3 <= nums.length <= 10⁵
 *        ◦ -10⁵ <= nums[i] <= 10⁵
 */

import java.util.Scanner;

public class LeetCode_3732_Maximum_Product_of_Three_Elements_After_One_Replacement {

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

        System.out.println("maximum product achievable: ");
        System.out.println(maxProduct(nums));
    }

    /// Solution
    static long maxProduct(int[] nums) {
        int mx = Integer.MIN_VALUE;
        int mx2 = Integer.MIN_VALUE;

        for (int ele : nums) {
            int val = Math.abs(ele);

            if (val > mx) {
                mx2 = mx;
                mx = val;
            } else if (val > mx2) {
                mx2 = val;
            }
        }

        return 100000L * mx * mx2;
    }
}
