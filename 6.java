// Practical 6: Graph - Minimum Spanning Tree
// Algorithms: Kruskal's Algorithm and Prim's Algorithm

import java.util.*;

class Edge implements Comparable<Edge> {
    int src, dest, weight;

    public Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

class DisjointSet {
    int[] parent, rank;

    public DisjointSet(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX != rootY) {
            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
        }
    }
}

public class Practical6_MinimumSpanningTree {
    private int vertices;
    private List<Edge> edges;
    private String[] departments;

    public Practical6_MinimumSpanningTree(int vertices) {
        this.vertices = vertices;
        this.edges = new ArrayList<>();
        this.departments = new String[vertices];
    }

    public void setDepartmentName(int index, String name) {
        departments[index] = name;
    }

    public void addEdge(int src, int dest, int weight) {
        edges.add(new Edge(src, dest, weight));
    }

    // Kruskal's Algorithm
    public void kruskalMST() {
        List<Edge> result = new ArrayList<>();
        Collections.sort(edges);

        DisjointSet ds = new DisjointSet(vertices);
        int totalWeight = 0;

        for (Edge edge : edges) {
            int srcRoot = ds.find(edge.src);
            int destRoot = ds.find(edge.dest);

            if (srcRoot != destRoot) {
                result.add(edge);
                totalWeight += edge.weight;
                ds.union(srcRoot, destRoot);
            }
        }

        System.out.println("\n===== KRUSKAL'S ALGORITHM - MST =====");
        System.out.println("Edges in Minimum Spanning Tree:");
        System.out.println("From\t\t\tTo\t\t\tWeight");
        System.out.println("----------------------------------------------------------");

        for (Edge edge : result) {
            System.out.printf("%-20s\t%-20s\t%d%n", 
                departments[edge.src], 
                departments[edge.dest], 
                edge.weight);
        }

        System.out.println("\nTotal Weight of MST: " + totalWeight + " meters");
    }

    // Prim's Algorithm
    public void primMST() {
        boolean[] inMST = new boolean[vertices];
        int[] key = new int[vertices];
        int[] parent = new int[vertices];

        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        // Create adjacency matrix
        int[][] graph = new int[vertices][vertices];
        for (int i = 0; i < vertices; i++) {
            Arrays.fill(graph[i], 0);
        }

        for (Edge edge : edges) {
            graph[edge.src][edge.dest] = edge.weight;
            graph[edge.dest][edge.src] = edge.weight;
        }

        key[0] = 0;
        int totalWeight = 0;

        for (int count = 0; count < vertices; count++) {
            int u = minKey(key, inMST);
            inMST[u] = true;

            for (int v = 0; v < vertices; v++) {
                if (graph[u][v] != 0 && !inMST[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }

        System.out.println("\n===== PRIM'S ALGORITHM - MST =====");
        System.out.println("Edges in Minimum Spanning Tree:");
        System.out.println("From\t\t\tTo\t\t\tWeight");
        System.out.println("----------------------------------------------------------");

        for (int i = 1; i < vertices; i++) {
            System.out.printf("%-20s\t%-20s\t%d%n", 
                departments[parent[i]], 
                departments[i], 
                graph[i][parent[i]]);
            totalWeight += graph[i][parent[i]];
        }

        System.out.println("\nTotal Weight of MST: " + totalWeight + " meters");
    }

    private int minKey(int[] key, boolean[] inMST) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < vertices; v++) {
            if (!inMST[v] && key[v] < min) {
                min = key[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    public void displayGraph() {
        System.out.println("\n===== COLLEGE CAMPUS GRAPH =====");
        System.out.println("Departments/Institutes:");
        for (int i = 0; i < vertices; i++) {
            System.out.println(i + ". " + departments[i]);
        }

        System.out.println("\nEdges (Distances in meters):");
        System.out.println("From\t\t\tTo\t\t\tDistance");
        System.out.println("----------------------------------------------------------");

        for (Edge edge : edges) {
            System.out.printf("%-20s\t%-20s\t%d%n", 
                departments[edge.src], 
                departments[edge.dest], 
                edge.weight);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample college campus graph
        int numDepartments = 6;
        Practical6_MinimumSpanningTree graph = new Practical6_MinimumSpanningTree(numDepartments);

        // Set department names
        graph.setDepartmentName(0, "IT Department");
        graph.setDepartmentName(1, "Computer Dept");
        graph.setDepartmentName(2, "Mechanical Dept");
        graph.setDepartmentName(3, "Civil Department");
        graph.setDepartmentName(4, "Library");
        graph.setDepartmentName(5, "Admin Block");

        // Add edges (distances in meters)
        graph.addEdge(0, 1, 100);  // IT to Computer
        graph.addEdge(0, 2, 150);  // IT to Mechanical
        graph.addEdge(1, 2, 120);  // Computer to Mechanical
        graph.addEdge(1, 3, 200);  // Computer to Civil
        graph.addEdge(2, 3, 180);  // Mechanical to Civil
        graph.addEdge(2, 4, 140);  // Mechanical to Library
        graph.addEdge(3, 4, 160);  // Civil to Library
        graph.addEdge(3, 5, 190);  // Civil to Admin
        graph.addEdge(4, 5, 110);  // Library to Admin

        while (true) {
            System.out.println("\n===== MINIMUM SPANNING TREE =====");
            System.out.println("1. Display College Campus Graph");
            System.out.println("2. Find MST using Kruskal's Algorithm");
            System.out.println("3. Find MST using Prim's Algorithm");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    graph.displayGraph();
                    break;

                case 2:
                    graph.kruskalMST();
                    break;

                case 3:
                    graph.primMST();
                    break;

                case 4:
                    System.out.println("Exiting program. Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
