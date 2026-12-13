package Graph;/*
 *
 * https://www.geeksforgeeks.org/problems/length-of-longest-cycle-in-a-graph/1
 *
 * # Length of Longest Cycle in a Graph
 *
 *   Q. Given a directed graph with V vertices numbered from 0 to V-1 and E edges, represented as a 2D array edges[][],
 *      where each entry edges[i] = [u, v] denotes an edge between vertices u and v. Each node has at most one outgoing
 *      edge. Your task is to find the length of the longest cycle present in the graph. If no cycle exists, return -1.
 *
 *      Note: A cycle is a path that starts and ends at the same vertex.
 *
 *    Ex.
 *      Input : V = 7,
 *              edges[][] = [[0, 5],
 *                           [1, 0],                (0) ------------> (5)
 *                           [2, 4],                 ^                  \
 *                           [3, 1],                 |                   v
 *                           [4, 6],                (1) <---- (3) <---- (6) <---- (4) <---- (2)
 *                           [5, 6],
 *                           [6, 3]]
 *      Output: 5
 *      Explanation: longest Cycle is 0->5->6->3->1->0
 *
 *  Constraints:
 *          1 ≤ V, E ≤ 10⁴
 *          0 ≤ edges[i][0], edges[i][1] < V
 */

import java.util.Arrays;

public class Graph_Length_of_Longest_Cycle_in_a_Graph {

    /// main Method
    public static void main(String[] args) {
        int V = 12;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        adj.add(new ArrayList<>(List.of(5)));
        adj.add(new ArrayList<>(List.of(0)));
        adj.add(new ArrayList<>(List.of(4)));
        adj.add(new ArrayList<>(List.of(1)));
        adj.add(new ArrayList<>(List.of(6)));
        adj.add(new ArrayList<>(List.of(6)));
        adj.add(new ArrayList<>(List.of(3)));

        System.out.println("Longest Cycle in this graph: " + longestCycle(adj));
    }

    /// Solution
    static int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V = adj.size();
        int[] next = new int[V];

        for (int i = 0; i < V; i++) {
            ArrayList<Integer> list = adj.get(i);
            next[i] = (list.isEmpty()) ? -1 : list.get(0);
        }

        int maxLen = -1;
        int idx = 1;
        int[] dist = new int[V];
        int[] path = new int[V];

        for (int i = 0; i < V; i++) {
            if (path[i] == 0) {
                int u = i;
                int v = next[u];
                dist[u] = 1;
                path[u] = idx;

                while (v != -1 && path[v] == 0) {
                    dist[v] = dist[u] + 1;
                    path[v] = idx;
                    u = v;
                    v = next[v];
                }

                if (v != -1 && path[v] == idx) {
                    int len = dist[u] - dist[v] + 1;
                    maxLen = Math.max(maxLen, len);
                }

                idx++;
            }
        }

        return maxLen;
    }
}
