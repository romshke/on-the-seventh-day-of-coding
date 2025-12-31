import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    static Graph parseGraph(File file) {
        Graph graph = new Graph();

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (line.isBlank()) {
                    break;
                }

                String[] parts = line.split(",");
                graph.addEdge(parts[0], parts[1]);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return graph;
    }

    public static int countExtraBridgeCrossings(Graph graph) {
        int counter = 0;
        Map<String, List<String>> adjacencyList = graph.getAdjacencyList();

        for (String vertex : adjacencyList.keySet()){
            if (adjacencyList.get(vertex).size() % 2 == 1){
                counter++;
            }
        }

        return counter == 0 || counter == 2 ? 0 : counter / 2 - 1;
    }

    public static void main(String[] args) {
        File file = new File("src/main/resources/hyperskill-dataset-119110310.txt");
        Graph graph = parseGraph(file);
        System.out.println(countExtraBridgeCrossings(graph));
    }
}
