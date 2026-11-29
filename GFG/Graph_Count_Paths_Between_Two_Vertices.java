package Graph;/*
 *
 * https://www.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1
 *
 * # Count Paths Between Two Vertices
 *
 *   Q. Given a Directed Acyclic Graph (DAG) with V vertices numbered from 0 to V - 1, represented by an adjacency list
 *      adj[][], where adj[i] contains all vertices reachable from vertex i through a directed edge.
 *
 *      You are also given two vertices u and v, count the total number of distinct paths from vertex u to vertex v.
 *      If no path exists between vertex u and vertex v, return 0.
 *
 *      Note: Since the number of distinct paths can be very large, return modulo 10⁹ + 7.
 *
 *    Ex.
 *      Input : adj[][] = [[1, 2, 4],
 *                         [3, 4],
 *                         [4],
 *                         [2],
 *                         []],
 *              u = 0,
 *              v = 4
 *      Output: 4
 *      Explanation:
 *              There are 4 paths from 0 to 4.
 *              0 -> 4
 *              0 -> 1 -> 4
 *              0 -> 2 -> 4
 *              0 -> 1 -> 3 -> 2 -> 4.
 *
 *  Constraints:
 *        ◦ 2 ≤ adj.size() ≤ 5 * 10⁴
 *        ◦ 0 ≤ adj[i][j], u, v < adj.size()
 *        ◦ u != v
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Graph_Count_Paths_Between_Two_Vertices {

    /// main Method
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        adj.add(new ArrayList<>(List.of(1, 2, 4)));
        adj.add(new ArrayList<>(List.of(3, 4)));
        adj.add(new ArrayList<>(List.of(4)));
        adj.add(new ArrayList<>(List.of(2)));
        adj.add(new ArrayList<>());

        int u = 0;
        int v = 4;

        System.out.println(countPaths(adj, u, v));
    }

    /// Solution
    private static final long MOD = (long) (1e9 + 7);

    static int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        // potd.code.hub
        int n = adj.size();
        long[] seen = new long[n];

        Arrays.fill(seen, -1);
        seen[v] = 1;

        return (int) solve(u, v, adj, seen);
    }

    private static long solve(int src, int dst, ArrayList<ArrayList<Integer>> adj, long[] seen) {
        // base case
        if (seen[src] != -1) return seen[src];

        //self work
        long pathCount = 0;

        for (int nxt : adj.get(src)) {
            pathCount = (pathCount + solve(nxt, dst, adj, seen)) % MOD;
        }

        return seen[src] = pathCount;
    }
}
