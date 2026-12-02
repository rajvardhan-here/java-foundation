import java.util.ArrayList;
import java.util.List;

public class DepthFirstSearch {
    private final List<List<Integer>> graph;

    public DepthFirstSearch(int vertices) {
        graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());
    }

    public void addEdge(int from, int to) {
        graph.get(from).add(to);
        graph.get(to).add(from);
    }

    public void traverse(int start) {
        boolean[] visited = new boolean[graph.size()];
        visit(start, visited);
        System.out.println();
    }

    private void visit(int vertex, boolean[] visited) {
        visited[vertex] = true;
        System.out.print(vertex + " ");
        for (int neighbor : graph.get(vertex))
            if (!visited[neighbor]) visit(neighbor, visited);
    }

    public static void main(String[] args) {
        DepthFirstSearch dfs = new DepthFirstSearch(4);
        dfs.addEdge(0, 1); dfs.addEdge(0, 2); dfs.addEdge(1, 3);
        dfs.traverse(0);
    }
}
