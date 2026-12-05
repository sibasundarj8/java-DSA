package Stack;/*
 *
 * https://leetcode.com/problems/resulting-string-after-adjacent-removals/
 *
 * # LC. 3561. Resulting String After Adjacent Removals
 *
 *   Q. You are given a string s consisting of lowercase English letters.
 *
 *      You must repeatedly perform the following operation while the string s has at least two consecutive characters:
 *        ◦ Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in
 *          either order (e.g., 'a' and 'b', or 'b' and 'a').
 *        ◦ Shift the remaining characters to the left to fill the gap.
 *
 *      Return the resulting string after no more operations can be performed.
 *
 *      Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.
 *
 *    Ex.
 *      Input : s = "zadb"
 *      Output: "db"
 *      Explanation:
 *              Remove "za" from the string, leaving "db" as the remaining string.
 *              No further operations are possible. Thus, the resulting string after all possible removals is "db".
 *
 *  Constraints:
 *        ◦ 1 <= s.length <= 10⁵
 *        ◦ s consists only of lowercase English letters.
 */

import java.util.Scanner;

public class S23_Resulting_String_After_Adjacent_Removals {

    /// main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("s: ");
        String s = sc.next();

        System.out.print("res: ");
        System.out.println(resultingString(s));
    }

    /// Solution
    static String resultingString(String s) {
        // potd.code.hub
        int n = s.length();
        char[] st = new char[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            char cur = s.charAt(i);

            if (top >= 0) {
                int dif = Math.abs(st[top] - cur);

                if (dif == 1 || dif == 25) {
                    top--;
                    continue;
                }

            }

            st[++top] = cur;
        }

        return String.valueOf(st, 0, top + 1);
    }
}
