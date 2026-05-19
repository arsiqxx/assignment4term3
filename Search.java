import java.util.List;
public abstract class Search<V> {
    protected WeightedGraph<V> graph;
    protected Vertex<V> start;
    public Search(WeightedGraph<V> graph, V startData) {
        this.graph = graph;
        this.start = graph.getVertex(startData);
    }
    public abstract List<Vertex<V>> search();
}
