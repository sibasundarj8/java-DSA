package Graph;/*
 *
 * https://www.geeksforgeeks.org/problems/is-it-a-tree/1
 *
 * # Graph is Tree or Not
 *
 *   Q. Given an undirected graph with V vertices numbered from 0 to V - 1 and an edge list edges[][], where each edge
 *      is represented as [u, v], indicating an edge between vertices u and v, check whether the graph is a tree.
 *
 *      Return true if the graph is a tree; otherwise, return false.
 *
 *      Note: The input graph can have self-loops and multiple edges.
 *
 *    Ex.
 *      Input : V = 4, edges = [[0, 1], [0, 2], [1, 2], [2, 3]]
 *      Output: false
 *      Explanation: The graph contains a cycle, therefore it is not a tree.
 *
 *  Constraints:
 *        ◦ 1 ≤ V ≤ 10⁵
 *        ◦ 0 ≤ edges.size() ≤ 10⁵
 *        ◦ 0 ≤ edges[i][j] < V
 *        ◦ edges[i].size() = 2
 */

import java.util.Scanner;

public class Graph_Graph_is_Tree_or_Not {

    /// main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Number of vertices: ");
        int V = sc.nextInt();

        System.out.println("Number of edges: ");
        int n = sc.nextInt();
        int[][] edges = new int[n][2];

        System.out.println("Enter edges: ");
        for (int i = 0; i < n; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }

        System.out.print("is this a tree: ");
        System.out.println(isTree(V, edges) ? "YES" : "NO");
    }

    /// Solution
    static boolean isTree(int V, int[][] edges) {
        // potd.code.hub
        int[] par = new int[V];
        int[] rnk = new int[V];

        for (int i = 0; i < V; i++) {
            par[i] = i;
        }

        for (int[] edge : edges) {
            int x = edge[0];
            int y = edge[1];

            int pX = find(x, par);
            int pY = find(y, par);

            if (pX == pY) return false;

            if (rnk[pX] < rnk[pY]) par[pX] = pY;
            else if (rnk[pX] > rnk[pY]) par[pY] = pX;
            else {
                par[pX] = pY;
                rnk[pY]++;
            }
        }

        return V - 1 == edges.length;
    }

    private static int find(int x, int[] par) {
        if (par[x] == x) return x;
        return par[x] = find(par[x], par);
    }
}
