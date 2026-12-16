package Graph;/*
 *
 * https://www.geeksforgeeks.org/problems/euler-circuit-and-path/1
 *
 * # Euler Circuit and Path
 *
 *   Q. A Eulerian Path is a path in a graph that visits every edge exactly once. A Eulerian Circuit is a Eulerian
 *      Path that starts and ends at the same vertex.
 *
 *      Given an undirected graph represented by an adjacency list adj[][], where adj[i] contains all vertices connected
 *      to vertex i by an edge, determine whether the graph contains a Eulerian Path or a Eulerian Circuit.
 *
 *      Return- 2 if the graph contains a Eulerian Circuit.
 *      Return- 1 if the graph contains a Eulerian Path but not a Eulerian Circuit.
 *      Return- 0 if the graph contains neither.
 *
 *    Ex.
 *      Input : adj[][] = [[1, 2], [0, 2], [0, 1]]
 *                                                      0
 *                                                    /   \
 *                                                   1 ——— 2
 *      Output: 2
 *      Explanation: Following is a eulerian circuit in the mentioned graph: 1 -> 2 -> 0 -> 1
 *
 *  Constraints:
 *        ◦ 1 ≤ adj.size() ≤ 10⁵
 *        ◦ 0 ≤ adj[i][j] < adj.size()
 */

import java.util.ArrayList;
import java.util.List;

public class Graph_Euler_Circuit_and_Path {

    /// main Method
    public static void main(String[] args) {
        System.out.print("""
                Given graph:
                               0
                             /   \\
                            1 ——— 2
                """);
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        adj.add(new ArrayList<>(List.of(1, 2)));
        adj.add(new ArrayList<>(List.of(0, 2)));
        adj.add(new ArrayList<>(List.of(0, 1)));

        String[] res = {
                "graph contains neither Eulerian Path nor Eulerian Circuit",
                "Eulerian Path but not an Eulerian Circuit",
                "Eulerian Circuit"
        };

        System.out.println(res[isEulerCircuit(adj)]);
    }

    /// Solution
    static int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        // potd.code.hub
        int V = adj.size();
        int start = -1;
        int nodeWithOddDegree = 0;
        int nonZeroDegree = 0;

        for (int i = 0; i < V; i++) {
            int degree = adj.get(i).size();

            if (degree > 0) {
                start = i;
                nonZeroDegree++;
                if ((degree & 1) == 1) nodeWithOddDegree++;
            }
        }

        // neither Euler circuit nor Euler path
        if (nodeWithOddDegree != 0 && nodeWithOddDegree != 2) {
            return 0;
        }

        // if all there is no edges: Euler circuit
        if (start == -1) {
            return 2;
        }

        // checking, single component or not.
        int[] queue = new int[nonZeroDegree];
        boolean[] visited = new boolean[V];
        int head = -1;
        int tail = 0;

        queue[++head] = start;
        visited[start] = true;

        while (tail <= head) {
            int u = queue[tail++];

            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue[++head] = v;
                }
            }
        }

        // not a single component. So, neither Euler circuit nor path.
        if (tail != nonZeroDegree) {
            return 0;
        }

        return (nodeWithOddDegree == 0) ? 2 : 1;
    }
}
