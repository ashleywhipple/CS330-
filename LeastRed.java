import java.util.*;

public class LeastRed {
    public ArrayList<Boolean> leastRed(int n, int[][] edges) {
        // Graph representation
        ArrayList<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Building the adjacency list
        for (int[] edge : edges) {
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }

        // Array to store the color (True for red, False for blue, null if unvisited)
        Boolean[] colors = new Boolean[n];

        // Result arraylist to store the final colors
        ArrayList<Boolean> result = new ArrayList<>(Collections.nCopies(n, false));

        // Minimize red vertices by trying to color the first unvisited node blue when possible
        for (int i = 0; i < n; i++) {
            if (colors[i] == null) {
                if (!bfsCheck(graph, i, colors)) {
                    return null; // Return null if the graph is not bipartite
                }
            }
        }

        // Fill the result list based on the colors array
        for (int i = 0; i < n; i++) {
            result.set(i, colors[i] == Boolean.TRUE); // True if red, False if blue
        }

        return result;
    }

    private boolean bfsCheck(ArrayList<Integer>[] graph, int start, Boolean[] colors) {
        // Queue for BFS traversal
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        colors[start] = false; // Color the first node as blue (False)

        // Counters to keep track of red and blue nodes in the component
        int redCount = 0, blueCount = 1;

        // BFS traversal
        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int neighbor : graph[node]) {
                if (colors[neighbor] == null) {
                    // Color the neighbor with the opposite color
                    colors[neighbor] = !colors[node];
                    if (colors[neighbor] == true) redCount++;
                    else blueCount++;
                    queue.add(neighbor);
                } else if (colors[neighbor] == colors[node]) {
                    // If the neighbor has the same color, the graph is not bipartite
                    return false;
                }
            }
        }

        // If there are more red nodes than blue, swap the colors to minimize red
        if (redCount > blueCount) {
            for (int i = 0; i < colors.length; i++) {
                if (colors[i] != null) {
                    colors[i] = !colors[i]; // Swap colors to minimize red
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        LeastRed solution = new LeastRed();

        // Test cases
        int[][] edges1 = {{0, 1}};
        System.out.println(solution.leastRed(2, edges1)); // Should print [false, true]

        int[][] edges2 = {{0, 1}, {1, 2}, {2, 0}};
        System.out.println(solution.leastRed(3, edges2)); // Should print null (graph is not bipartite)

        int[][] edges3 = {{0, 1}, {1, 2}, {2, 3}, {3, 0}};
        System.out.println(solution.leastRed(4, edges3)); // Should print [false, true, false, true]
    }
}
