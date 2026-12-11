package LeetCode;/*
 *
 * https://leetcode.com/problems/subsequence-after-one-replacement/
 *
 * # LC. 3983. Subsequence After One Replacement
 *
 *   Q. You are given two strings s and t consisting of lowercase English letters.
 *
 *      You may choose at most one index in s and replace the character at that index with any lowercase
 *      English letter.
 *
 *      Return true if it is possible to make s a subsequence of t; otherwise, return false.
 *
 *    Ex.
 *      Input : s = "cat",
 *              t = "chat"
 *      Output: true
 *      Explanation:
 *              Replace s[1] from 'a' to 'h'. The resulting string is "cht".
 *              "cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in order.
 *
 *  Constraints:
 *        ◦ 1 <= s.length, t.length <= 10⁵
 *        ◦ s and t consist only of lowercase English letters.
 */

import java.util.Scanner;

public class LeetCode_3983_Subsequence_After_One_Replacement {

    /// main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("s: ");
        String s = sc.next();

        System.out.print("t: ");
        String t = sc.next();

        System.out.println("is possible to make s a subsequence of t: ");
        System.out.println(canMakeSubsequence(s, t));
    }

    /// Solution
    static boolean canMakeSubsequence(String s, String t) {
        int n = t.length();
        int m = s.length();
        int[] matchedLast = new int[n + 1];

        int si = m - 1;
        int matched = 0;

        for (int ti = n - 1; ti >= 0; ti--) {
            if (si >= 0 && s.charAt(si) == t.charAt(ti)) {
                matched++;
                si--;
            }

            matchedLast[ti] = matched;
        }

        if (matched == m) {
            return true;
        }

        matched = 0;
        si = 0;

        for (int ti = 0; ti < n; ti++) {
            if (matched + 1 + matchedLast[ti + 1] >= m) {
                return true;
            }

            if (si < m && s.charAt(si) == t.charAt(ti)) {
                matched++;
                si++;
            }
        }

        return false;
    }
}
