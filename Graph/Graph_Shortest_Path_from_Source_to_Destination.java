package Graph;/*
 *
 * https://www.geeksforgeeks.org/problems/shortest-path-in-weighted-undirected-graph/1
 *
 * # Shortest Path from Source to Destination
 *
 *   Q. Given an undirected weighted graph with V vertices numbered from 1 to V, represented by an adjacency list
 *      adj[][][], where adj[u] contains pairs [v, w] representing an undirected edge between vertices u and v with
 *      weight w.
 *
 *      You are also given two vertices src and dest. Find the shortest path from src to dest.
 *
 *      If multiple shortest paths exist with the same total weight, return the one whose sequence of vertices is
 *      lexicographically smallest.
 *
 *      If no path exists between src and dest, return {-1}.
 *      Note: The graph contains only positive-weighted edges, and the adjacency list follows 1-based indexing.
 *
 *    Ex.
 *      Input: adj[][][] = [[[2, 2], [4, 1]],
 *                          [[1, 2], [5, 5], [3, 4]],
 *                          [[2, 4], [4, 3], [5, 1]],
 *                          [[1, 1], [3, 3]],
 *                          [[2, 5],[3, 1]]],
 *              src = 1,
 *              dest = 5
 *      Output: [1, 4, 3, 5]
 *      Explanation: The shortest path from vertex 1 to vertex 5 is 1 -> 4 -> 3 -> 5 with a total weight of 5.
 *
 *  Constraints:
 *        ◦ 2 ≤ adj.size() ≤ 5 * 10⁴
 *        ◦ 1 ≤ adj[i][j][0], src, dest ≤ adj.size()
 *        ◦ 1 ≤ adj[i][j][1] ≤ 10⁴
 *        ◦ src != dest
 */

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class Graph_Shortest_Path_from_Source_to_Destination {

    /// main Method
    public static void main(String[] args) {
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();

        adj.add(new ArrayList<>(List.of(new ArrayList<>(List.of(2, 2)), new ArrayList<>(List.of(4, 1)))));
        adj.add(new ArrayList<>(List.of(new ArrayList<>(List.of(1, 2)), new ArrayList<>(List.of(5, 5)), new ArrayList<>(List.of(3, 4)))));
        adj.add(new ArrayList<>(List.of(new ArrayList<>(List.of(2, 4)), new ArrayList<>(List.of(4, 3)), new ArrayList<>(List.of(5, 1)))));
        adj.add(new ArrayList<>(List.of(new ArrayList<>(List.of(1, 1)), new ArrayList<>(List.of(3, 3)))));
        adj.add(new ArrayList<>(List.of(new ArrayList<>(List.of(2, 5)), new ArrayList<>(List.of(3, 1)))));

        System.out.println("res: " + shortestPath(adj, 1, 5));
    }

    /// Solution
    static ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {
        // potd.code.hub
        if (src == dest) {
            ArrayList<Integer> single = new ArrayList<>(1);
            single.add(src);
            return single;
        }

        src--;  // now it is in 0-based indexing
        dest--;
        int V = adj.size();

        PriorityQueue<Long> pq = new PriorityQueue<>(V);
        int[] dist = new int[V];
        int[] path = new int[V];

        for (int i = 0; i < V; i++) {
            dist[i] = Integer.MAX_VALUE;
            path[i] = -1;
        }

        boolean found = false;
        pq.offer((long) dest);
        dist[dest] = 0;

        while (!pq.isEmpty()) {
            long cur = pq.poll();
            int u = (int) cur;
            int d = (int) (cur >>> 32);

            if (u == src) {
                found = true;
                break;
            }

            for (ArrayList<Integer> next : adj.get(u)) {
                int v = next.get(0) - 1;
                int w = next.get(1);
                int nd = d + w;

                if (nd < dist[v]) {
                    dist[v] = nd;
                    path[v] = u;
                    pq.offer(((long) nd << 32) | v);
                } else if (nd == dist[v] && u < path[v]) {
                    path[v] = u;
                }
            }
        }

        if (!found) {
            return new ArrayList<>(List.of(-1));
        }

        ArrayList<Integer> res = new ArrayList<>();
        int temp = src;

        while (temp != dest) {
            res.add(temp + 1);
            temp = path[temp];
        }

        res.add(dest + 1);

        return res;
    }
}
