// Practical 7: Dijkstra's Shortest Path Algorithm
// Finding shortest path from single source to all destinations

import java.util.*;

public class Practical7_DijkstraShortestPath {
    private int vertices;
    private int[][] adjacencyMatrix;
    private String[] landmarks;

    public Practical7_DijkstraShortestPath(int vertices) {
        this.vertices = vertices;
        this.adjacencyMatrix = new int[vertices][vertices];
        this.landmarks = new String[vertices];

        // Initialize adjacency matrix with 0 (no edge)
        for (int i = 0; i < vertices; i++) {
            Arrays.fill(adjacencyMatrix[i], 0);
        }
    }

    public void setLandmarkName(int index, String name) {
        landmarks[index] = name;
    }

    public void addEdge(int src, int dest, int weight) {
        adjacencyMatrix[src][dest] = weight;
        adjacencyMatrix[dest][src] = weight; // Undirected graph
    }

    // Dijkstra's Algorithm
    public void dijkstraShortestPath(int source) {
        int[] distance = new int[vertices];
        boolean[] visited = new boolean[vertices];
        int[] parent = new int[vertices];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        distance[source] = 0;

        for (int count = 0; count < vertices - 1; count++) {
            int u = minDistance(distance, visited);
            visited[u] = true;

            for (int v = 0; v < vertices; v++) {
                if (!visited[v] && adjacencyMatrix[u][v] != 0 && 
                    distance[u] != Integer.MAX_VALUE && 
                    distance[u] + adjacencyMatrix[u][v] < distance[v]) {

                    distance[v] = distance[u] + adjacencyMatrix[u][v];
                    parent[v] = u;
                }
            }
        }

        printSolution(source, distance, parent);
    }

    private int minDistance(int[] distance, boolean[] visited) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < vertices; v++) {
            if (!visited[v] && distance[v] <= min) {
                min = distance[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    private void printSolution(int source, int[] distance, int[] parent) {
        System.out.println("\n===== DIJKSTRA'S SHORTEST PATH =====");
        System.out.println("Source: " + landmarks[source]);
        System.out.println("\nShortest paths from " + landmarks[source] + " to all destinations:");
        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-25s %-15s %s%n", "Destination", "Distance", "Path");
        System.out.println("----------------------------------------------------------------");

        for (int i = 0; i < vertices; i++) {
            if (i != source) {
                System.out.printf("%-25s %-15d ", landmarks[i], distance[i]);
                printPath(parent, i);
                System.out.println();
            }
        }
    }

    private void printPath(int[] parent, int destination) {
        if (parent[destination] == -1) {
            System.out.print(landmarks[destination]);
            return;
        }

        printPath(parent, parent[destination]);
        System.out.print(" -> " + landmarks[destination]);
    }

    public void displayGraph() {
        System.out.println("\n===== CITY GRAPH =====");
        System.out.println("Landmarks:");
        for (int i = 0; i < vertices; i++) {
            System.out.println(i + ". " + landmarks[i]);
        }

        System.out.println("\nAdjacency Matrix (Distances in km):");
        System.out.print("        ");
        for (int i = 0; i < vertices; i++) {
            System.out.printf("%-8s", i);
        }
        System.out.println();

        for (int i = 0; i < vertices; i++) {
            System.out.printf("%-8d", i);
            for (int j = 0; j < vertices; j++) {
                System.out.printf("%-8d", adjacencyMatrix[i][j]);
            }
            System.out.println();
        }

        System.out.println("\nEdges (Distances in km):");
        System.out.println("From\t\t\tTo\t\t\tDistance");
        System.out.println("----------------------------------------------------------");

        for (int i = 0; i < vertices; i++) {
            for (int j = i + 1; j < vertices; j++) {
                if (adjacencyMatrix[i][j] != 0) {
                    System.out.printf("%-20s\t%-20s\t%d%n", 
                        landmarks[i], landmarks[j], adjacencyMatrix[i][j]);
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample city graph
        int numLandmarks = 7;
        Practical7_DijkstraShortestPath graph = new Practical7_DijkstraShortestPath(numLandmarks);

        // Set landmark names
        graph.setLandmarkName(0, "Railway Station");
        graph.setLandmarkName(1, "Shopping Mall");
        graph.setLandmarkName(2, "Hospital");
        graph.setLandmarkName(3, "University");
        graph.setLandmarkName(4, "Airport");
        graph.setLandmarkName(5, "Bus Stand");
        graph.setLandmarkName(6, "Garden");

        // Add edges (distances in km)
        graph.addEdge(0, 1, 4);   // Railway Station to Shopping Mall
        graph.addEdge(0, 5, 2);   // Railway Station to Bus Stand
        graph.addEdge(1, 2, 5);   // Shopping Mall to Hospital
        graph.addEdge(1, 3, 10);  // Shopping Mall to University
        graph.addEdge(2, 3, 3);   // Hospital to University
        graph.addEdge(2, 6, 6);   // Hospital to Garden
        graph.addEdge(3, 4, 8);   // University to Airport
        graph.addEdge(4, 6, 4);   // Airport to Garden
        graph.addEdge(5, 1, 3);   // Bus Stand to Shopping Mall
        graph.addEdge(5, 6, 7);   // Bus Stand to Garden

        while (true) {
            System.out.println("\n===== DIJKSTRA'S SHORTEST PATH ALGORITHM =====");
            System.out.println("1. Display City Graph");
            System.out.println("2. Find Shortest Path from a Source");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    graph.displayGraph();
                    break;

                case 2:
                    System.out.println("\nAvailable Landmarks:");
                    for (int i = 0; i < numLandmarks; i++) {
                        System.out.println(i + ". " + graph.landmarks[i]);
                    }
                    System.out.print("Enter source landmark index (0-" + (numLandmarks - 1) + "): ");
                    int source = sc.nextInt();

                    if (source >= 0 && source < numLandmarks) {
                        graph.dijkstraShortestPath(source);
                    } else {
                        System.out.println("Invalid source index!");
                    }
                    break;

                case 3:
                    System.out.println("Exiting program. Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
