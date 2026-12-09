package LeetCode;/*
 *
 * https://leetcode.com/problems/match-substring-after-replacement/
 *
 * # LC. 2301. Match Substring After Replacement
 *
 *   Q. You are given two strings s and sub. You are also given a 2D character array mappings where
 *      mappings[i] = [oldᵢ, newᵢ] indicates that you may perform the following operation any number of times:
 *          ◦ Replace a character oldᵢ of sub with newᵢ.
 *
 *      Each character in sub cannot be replaced more than once.
 *
 *      Return true if it is possible to make sub a substring of s by replacing zero or more characters according
 *      to mappings. Otherwise, return false.
 *
 *      A substring is a contiguous non-empty sequence of characters within a string.
 *
 *    Ex.
 *      Input : s = "Fool33tbaR",
 *              sub = "leetd",
 *              mappings = [["e", "3"],
 *                          ["t", "7"],
 *                          ["t", "8"],
 *                          ["d", "b"],
 *                          ["p", "b"]]
 *      Output: true
 *      Explanation: Replace the first and second 'e' in sub with '3' and 'd' in sub with 'b'.
 *                   Now sub = "l33tb" is a substring of s, so we return true.
 *
 *  Constraints:
 *        ◦ 1 <= sub.length <= s.length <= 5000
 *        ◦ 0 <= mappings.length <= 1000
 *        ◦ mappings[i].length == 2
 *        ◦ oldᵢ != newᵢ
 *        ◦ s and sub consist of uppercase and lowercase English letters and digits.
 *        ◦ oldᵢ and newᵢ are either uppercase or lowercase English letters or digits.
 */

import java.util.Scanner;

public class LeetCode_2301_Match_Substring_After_Replacement {

    /// main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("s: ");
        String s = sc.next();

        System.out.print("sub: ");
        String sub = sc.next();

        System.out.print("mapping[] size: ");
        int n = sc.nextInt();

        char[][] mappings = new char[n][2];
        System.out.println("mappings:");

        for (int i = 0; i < n; i++) {
            mappings[i][0] = sc.next().charAt(0);
            mappings[i][1] = sc.next().charAt(0);
        }

        System.out.println("is possible to make sub a substring of s: ");
        System.out.println(matchReplacement(s, sub, mappings));
    }

    /// Solution
    static boolean matchReplacement(String txt1, String pat1, char[][] mappings) {
        // potd.code.hub
        char[] txt = txt1.toCharArray();
        char[] pat = pat1.toCharArray();

        int n = txt.length;
        int m = pat.length;
        boolean[][] allowed = new boolean[128][128];

        for (int i = 0; i < 128; i++) {
            allowed[i][i] = true;
        }

        for (char[] mapping : mappings) {
            char src = mapping[0];
            char dst = mapping[1];
            allowed[src][dst] = true;
        }

        int pi = 0;
        int ti = 0;

        while (ti < n) {
            char tc = txt[ti];
            char pc = pat[pi];

            if (allowed[pc][tc]) {
                pi++;
                ti++;
            } else if (pi != 0) {
                ti -= pi - 1;
                pi = 0;
            } else ti++;

            if (pi == m) return true;
        }

        return false;
    }
}
