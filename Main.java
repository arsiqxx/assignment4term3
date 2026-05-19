// Main.java
public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>(false);
        graph.addEdge("A", "B", 5);
        graph.addEdge("A", "C", 2);
        graph.addEdge("B", "D", 1);
        graph.addEdge("C", "D", 7);
        graph.addEdge("C", "E", 3);
        graph.addEdge("D", "E", 1);
        System.out.println("BFS:");
        BreadthFirstSearch<String> bfs =
                new BreadthFirstSearch<>(graph, "A");
        for (Vertex<String> vertex : bfs.search()) {
            System.out.println(vertex);
        }
        System.out.println("\nDijkstra:");
        DijkstraSearch<String> dijkstra =
                new DijkstraSearch<>(graph, "A");
        dijkstra.search();
    }
}
