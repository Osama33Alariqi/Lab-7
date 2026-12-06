import java.util.List;

class Main {
  public static void main(String[] args) {
    // 1. Define the vertices (buildings) based on the campus map
    String [] vertices = {
            "Liberal Arts",
            "Student Services",
            "Health Careers & Sciences",
            "Health Technologies Center",
            "Recreation Center",
            "Technology Learning Center",
            "Business & Technology",
            "Theatre",
    };
    // 2-Define Edges
    int[][] edges = {
            {0,1}, {1,0},
            {0,6}, {6,0},
            {0,7}, {7,0},
            {1,2}, {2,1},
            {1,4}, {4,1},
            {1,5}, {5,1},
            {1,6}, {6,1},
            {1,7}, {7,1},
            {2,3}, {3,2},
            {2,4}, {4,2},
            {3,4}, {4,3},
            {6,7}, {7,6}
    };
    // 3. Create the graph (name "graph") using the vertices and edges
    UnweightedGraph<String> graph = new UnweightedGraph<>(vertices, edges);
    // 4. Perform a depth-first search (name "dfs")(DFS) starting from the "Business & Technology" building
    UnweightedGraph<String>.SearchTree dfs =
            graph.dfs(6);
    // 5. Retrieve and print the search order of the DFS traversal
    List<Integer> order = dfs.getSearchOrder();
      for (Integer integer : order) {
          System.out.println(graph.getVertex(integer));
      }
    // 6. Print the parent-child relationships for each vertex during the DFS traversal
    for (int i = 0; i < vertices.length; i++) {
      if (dfs.getParent(i) != -1){
        System.out.println("Parent: " + graph.getVertex(dfs.getParent(i)) + ", Child: " + graph.getVertex(i));
      }
    }
    // 7. Call the printPath method (assuming this method exists in the UnweightedGraph class)
    dfs.printPath(3);
    dfs.printPath(1);
    dfs.printPath(4);
     // 8. Call printTree() to print the entire DFS tree (assuming this method exists in the UnweightedGraph class)
    dfs.printTree();
    
  }
}