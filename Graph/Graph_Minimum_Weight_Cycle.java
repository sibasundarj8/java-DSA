package Graph;/*
 *
 * https://www.geeksforgeeks.org/problems/minimum-weight-cycle/1
 *
 * # Minimum Weight Cycle
 *
 *   Q. Given an undirected and weighted graph represented by an adjacency list adj[][][], where adj[u] contains pairs
 *      [v, w] representing an edge between vertices u and v with weight w.
 *
 *      Find the minimum weight cycle in the graph and return its total weight.
 *
 *      Note: The graph is guaranteed to contain at least one cycle.
 *
 *    Ex.
 *      Input : adj[][][] = [[[1, 3], [4, 1]],
 *                           [[0, 3], [2, 2], [4, 2], [3, 1]],
 *                           [[1, 2], [3, 3]],
 *                           [[1, 1], [4, 2], [2, 3]],
 *                           [[0, 1], [1, 2], [3, 2]]]
 *      Output: 5
 *      Explanation:
 *              Minimum-weighted cycle is  1 -> 3 -> 4 -> 1 with a total weight of 5(1 + 2 + 2).
 *
 *      Constraints:
 *              3 ≤ adj.size() ≤ 100
 *              0 ≤ adj[i][j][0] < adj.size()
 *              0 ≤ adj[i][j][1] ≤ 10³
 *              adj[i][j].size() = 2
 */

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class Graph_Minimum_Weight_Cycle {

    /// main Method
    public static void main(String[] args) {
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();

        adj.add(new ArrayList<>(
                List.of(
                        new ArrayList<>(List.of(1, 3)),
                        new ArrayList<>(List.of(4, 1))
                )
        ));

        adj.add(new ArrayList<>(
                List.of(
                        new ArrayList<>(List.of(0, 3)),
                        new ArrayList<>(List.of(2, 2)),
                        new ArrayList<>(List.of(4, 2)),
                        new ArrayList<>(List.of(3, 1))
                )
        ));

        adj.add(new ArrayList<>(
                List.of(
                        new ArrayList<>(List.of(1, 2)),
                        new ArrayList<>(List.of(3, 3))
                )
        ));

        adj.add(new ArrayList<>(
                List.of(
                        new ArrayList<>(List.of(1, 1)),
                        new ArrayList<>(List.of(4, 2)),
                        new ArrayList<>(List.of(2, 3))
                )
        ));

        adj.add(new ArrayList<>(
                List.of(
                        new ArrayList<>(List.of(0, 1)),
                        new ArrayList<>(List.of(1, 2)),
                        new ArrayList<>(List.of(3, 2))
                )
        ));

        System.out.println("res: " + findMinCycle(adj));
    }

    /// Solution
    static int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // potd.code.hub
        int V = adj.size();
        int minCycleWeight = Integer.MAX_VALUE;

        for (int u = 0; u < V; u++) {
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);

                if (u > v) {
                    continue;
                }

                int wv = edge.get(1);
                int cycleWright = shortestPath(u, v, adj);

                if (cycleWright != -1 && cycleWright + wv < minCycleWeight) {
                    minCycleWeight = cycleWright + wv;
                }
            }
        }

        return minCycleWeight;
    }

    private static int shortestPath(int src, int dst, ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        PriorityQueue<Long> pq = new PriorityQueue<>(n);
        boolean[] visited = new boolean[n];

        pq.add((long) src);

        while (!pq.isEmpty()) {
            long cur = pq.poll();
            int u = (int) (cur & 0XFFFFFFFFL);
            int wu = (int) (cur >>> 32);
            visited[u] = true;

            if (u == dst) {
                return wu;
            }

            for (ArrayList<Integer> nxt : adj.get(u)) {
                int v = nxt.get(0);
                int wv = nxt.get(1);

                if (u == src && v == dst) {
                    continue;
                }

                if (!visited[v]) {
                    pq.add(((long) (wu + wv) << 32) | v);
                }
            }
        }

        return -1;
    }
}
