/* ----------------------------------------------------------------------------  */
/*   ( The Authentic JS/JAVA CodeBuff )
 ___ _                      _              _ 
 | _ ) |_  __ _ _ _ __ _ __| |_ __ ____ _ (_)
 | _ \ ' \/ _` | '_/ _` / _` \ V  V / _` || |
 |___/_||_\__,_|_| \__,_\__,_|\_/\_/\__,_|/ |
                                        |__/ 
 */
/* --------------------------------------------------------------------------   */
/*    Youtube: https://youtube.com/@code-with-Bharadwaj                        */
/*    Github : https://github.com/Manu577228                                  */
/*    Portfolio : https://manu-bharadwaj-portfolio.vercel.app/portfolio       */
/* -----------------------------------------------------------------------  */

import java.io.*;
import java.util.*;

class Edge {
    int src, dest, weight;

    // Constructor for each edge with source, destination, and weight
    Edge(int s, int d, int w) {
        this.src = s;
        this.dest = d;
        this.weight = w;
    }
}

class Graph {
    int V;             // Number of vertices
    Edge[] edges;      // Array of all edges in the graph

    // Constructor
    Graph(int v, Edge[] e) {
        this.V = v;
        this.edges = e;
    }

    // Function to find the parent of a node (with path compression)
    int findParent(int[] parent, int i) {
        if (parent[i] != i)
            parent[i] = findParent(parent, parent[i]);
        return parent[i];
    }

    // Function to perform union of two subsets using rank
    void union(int[] parent, int[] rank, int x, int y) {
        int xroot = findParent(parent, x);
        int yroot = findParent(parent, y);

        // Attach smaller rank tree under root of high rank tree
        if (rank[xroot] < rank[yroot]) {
            parent[xroot] = yroot;
        } else if (rank[xroot] > rank[yroot]) {
            parent[yroot] = xroot;
        } else {
            // If ranks are same, make one as root and increment its rank
            parent[yroot] = xroot;
            rank[xroot]++;
        }
    }

    // Main function implementing Boruvka's algorithm
    void boruvkaMST() {
        int V = this.V;              // Number of vertices
        int E = edges.length;        // Number of edges

        int[] parent = new int[V];   // Stores parent of each node (for Union-Find)
        int[] rank = new int[V];     // Rank for union optimization
        int[] cheapest = new int[V]; // Stores the cheapest edge index for each component

        int numTrees = V;            // Initially, each vertex is its own component
        int mstWeight = 0;           // To store final MST weight

        // Step 1: Initialize parent and rank arrays
        for (int v = 0; v < V; v++) {
            parent[v] = v;
            rank[v] = 0;
            cheapest[v] = -1;
        }

        System.out.println("Initial number of trees (components): " + numTrees);

        // Step 2: Keep merging components until there is only one left
        while (numTrees > 1) {

            // Reset cheapest edges for the next iteration
            for (int v = 0; v < V; v++)
                cheapest[v] = -1;

            // Step 3: Traverse all edges and find the cheapest edge of every component
            for (int i = 0; i < E; i++) {
                int u = edges[i].src;
                int v = edges[i].dest;
                int w = edges[i].weight;

                // Find the components (or sets) of the two vertices
                int set1 = findParent(parent, u);
                int set2 = findParent(parent, v);

                // If they belong to the same set, ignore the edge
                if (set1 == set2)
                    continue;

                // Update cheapest edge for component set1
                if (cheapest[set1] == -1 || edges[cheapest[set1]].weight > w)
                    cheapest[set1] = i;

                // Update cheapest edge for component set2
                if (cheapest[set2] == -1 || edges[cheapest[set2]].weight > w)
                    cheapest[set2] = i;
            }

            // Step 4: Add all the selected cheapest edges to MST
            for (int i = 0; i < V; i++) {
                if (cheapest[i] != -1) {

                    int u = edges[cheapest[i]].src;
                    int v = edges[cheapest[i]].dest;
                    int w = edges[cheapest[i]].weight;

                    int set1 = findParent(parent, u);
                    int set2 = findParent(parent, v);

                    // If they are in different sets, add the edge to MST
                    if (set1 == set2)
                        continue;

                    union(parent, rank, set1, set2);

                    System.out.println("Edge (" + u + ", " + v + ") with weight " + w + " added to MST");

                    mstWeight += w;
                    numTrees--; // Decrease the count of components
                }
            }
        }

        // Step 5: Print the total weight of the MST
        System.out.println("\nFinal MST weight: " + mstWeight);
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        // Example graph with 4 vertices and 5 edges
        Edge[] edges = new Edge[]{
            new Edge(0, 1, 10),
            new Edge(0, 2, 6),
            new Edge(0, 3, 5),
            new Edge(1, 3, 15),
            new Edge(2, 3, 4)
        };

        // Create a graph instance and call Boruvka's MST method
        Graph g = new Graph(4, edges);
        g.boruvkaMST();
    }
}
