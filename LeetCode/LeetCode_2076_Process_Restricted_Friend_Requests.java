package LeetCode;/*
 *
 * https://leetcode.com/problems/process-restricted-friend-requests/
 *
 * # LC. 2076. Process Restricted Friend Requests
 *
 *   Q. You are given an integer n indicating the number of people in a network. Each person is labeled from 0 to n - 1.
 *
 *      You are also given a 0-indexed 2D integer array restrictions, where restrictions[i] = [xᵢ, yᵢ] means that person
 *      xᵢ and person yᵢ cannot become friends, either directly or indirectly through other people.
 *
 *      Initially, no one is friends with each other. You are given a list of friend requests as a 0-indexed 2D integer
 *      array requests, where requests[j] = [uⱼ, vⱼ] is a friend request between person uⱼ and person vⱼ.
 *
 *      A friend request is successful if uⱼ and vⱼ can be friends. Each friend request is processed in the given order
 *      (i.e., requests[j] occurs before requests[j + 1]), and upon a successful request, uⱼ and vⱼ become direct friends
 *      for all future friend requests.
 *
 *      Return a boolean array result, where each result[j] is true if the jth friend request is successful or false if
 *      it is not.
 *
 *      Note: If uⱼ and vⱼ are already direct friends, the request is still successful.
 *
 *    Ex.
 *      Input : n = 3,
 *              restrictions = [[0, 1]],
 *              requests = [[0, 2],
 *                          [2, 1]]
 *      Output: [true,false]
 *      Explanation:
 *              Request 0: Person 0 and person 2 can be friends, so they become direct friends.
 *              Request 1: Person 2 and person 1 cannot be friends since person 0 and person 1 would be indirect friends
 *              (1--2--0).
 *
 *  Constraints:
 *        ◦ 2 <= n <= 1000
 *        ◦ 0 <= restrictions.length <= 1000
 *        ◦ restrictions[i].length == 2
 *        ◦ 0 <= xᵢ, yᵢ <= n - 1
 *        ◦ xᵢ != yᵢ
 *        ◦ 1 <= requests.length <= 1000
 *        ◦ requests[j].length == 2
 *        ◦ 0 <= uⱼ, vⱼ <= n - 1
 *        ◦ uⱼ != vⱼ
 */

import java.util.Arrays;

public class LeetCode_2076_Process_Restricted_Friend_Requests {

    /// main Method
    public static void main(String[] args) {
        int n = 3;
        int[][] restrictions = {{0, 1}};
        int[][] requests = {{0, 2}, {2, 1}};

        System.out.println(Arrays.toString(friendRequests(n, restrictions, requests)));
    }

    /// Solution
    static boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int len = requests.length;
        boolean[] res = new boolean[len];

        for (int i = 0; i < len; i++) {
            int[] request = requests[i];
            int parentX = findParent(request[0], parent);
            int parentY = findParent(request[1], parent);

            if (parentX == parentY) {
                res[i] = true;
            } else {
                boolean canBeFriends = true;

                for (int[] restriction : restrictions) {
                    int parentU = findParent(restriction[0], parent);
                    int parentV = findParent(restriction[1], parent);

                    if (parentX == parentU && parentY == parentV || parentX == parentV && parentY == parentU) {
                        res[i] = canBeFriends = false;
                        break;
                    }
                }

                if (canBeFriends) {
                    res[i] = true;

                    if (size[parentX] <= size[parentY]) {
                        parent[parentX] = parentY;
                        size[parentY] += size[parentX];
                    } else {
                        parent[parentY] = parentX;
                        size[parentX] += size[parentY];
                    }
                }
            }
        }

        return res;
    }

    private static int findParent(int x, int[] parent) {
        // base case
        if (parent[x] == x) return x;
        // recursive case
        return parent[x] = findParent(parent[x], parent);
    }
}
