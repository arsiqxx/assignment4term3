import java.util.*;
public class BreadthFirstSearch<V> extends Search<V> {
    public BreadthFirstSearch(WeightedGraph<V> graph, V startData) {
        super(graph, startData);
    }
    @Override
    public List<Vertex<V>> search() {
        List<Vertex<V>> visited = new ArrayList<>();
        Queue<Vertex<V>> queue = new LinkedList<>();
        Set<Vertex<V>> seen = new HashSet<>();
        queue.add(start);
        seen.add(start);
        while (!queue.isEmpty()) {
            Vertex<V> current = queue.poll();
            visited.add(current);
            for (Vertex<V> neighbor : current.getAdjacentVertices().keySet()) {
                if (!seen.contains(neighbor)) {
                    seen.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return visited;
    }
}
