package Graph;/*
 *
 * https://www.geeksforgeeks.org/problems/ancestor-nodes-in-dag/1
 *
 * # Ancestor Nodes in DAG
 *
 *   Q. Given a Directed Acyclic Graph (DAG) with V vertices numbered from 0 to V - 1, represented as an adjacency list
 *      adj[][], where adj[u] contains all vertices directly reachable from vertex u.
 *
 *      Return a 2D array containing all ancestors of each vertex, sorted in ascending order.
 *
 *      A vertex u is considered an ancestor of vertex v if there exists a directed path from u to v in the graph.
 *
 *    Ex.
 *      Input : adj[][] = [[4], [2], [], [], [1, 3]]
 *      Output: [[], [0, 4], [0, 1, 4], [0, 4], [0]]
 *      Explanation:
 *              There is no ancestor of 0.
 *              Ancestors of 1 are 0, 4.
 *              Ancestors of 2 are 0, 1, 4.
 *              Ancestors of 3 are 0, 4.
 *              Ancestors of 4 is 0.
 *
 *  Constraints:
 *        ◦ 1 ≤ adj.size() ≤ 10³
 *        ◦ 0 ≤ adj[i][j] < adj.size()
 */

import java.util.ArrayList;
import java.util.List;

public class Graph_Ancestor_Nodes_in_DAG {

    /// main Method
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        graph.add(new ArrayList<>(List.of(4)));
        graph.add(new ArrayList<>(List.of(2)));
        graph.add(new ArrayList<>());
        graph.add(new ArrayList<>());
        graph.add(new ArrayList<>(List.of(1, 3)));

        System.out.println("Res: ");
        System.out.println(findAncestors(graph));
    }

    /// Solution
    static ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        // potd.code.hub
        int n = adj.size();

        // reversing the edges
        ArrayList<ArrayList<Integer>> adjRev = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            adjRev.add(new ArrayList<>());
        }

        for (int u = 0; u < n; u++) {
            for (int v : adj.get(u)) {
                adjRev.get(v).add(u);
            }
        }

        int id = 1;
        int[] visited = new int[n];
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (visited[i] != id) {
                dfs(i, adjRev, visited, id);

                ArrayList<Integer> ancestors = new ArrayList<>();

                for (int j = 0; j < n; j++) {
                    if (visited[j] == id && j != i) {
                        ancestors.add(j);
                    }
                }

                ans.add(ancestors);
                id++;
            }
        }

        return ans;
    }

    private static void dfs(int u, ArrayList<ArrayList<Integer>> adj, int[] visited, int id) {
        visited[u] = id;

        for (int v : adj.get(u)) {
            if (visited[v] != id) {
                dfs(v, adj, visited, id);
            }
        }
    }
}
