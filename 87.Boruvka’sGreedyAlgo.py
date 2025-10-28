# Borůvka’s Algorithm is a greedy algorithm used to find the Minimum Spanning Tree (MST) 
# of a weighted, connected, undirected graph.
# It repeatedly connects each component with the cheapest edge until all 
# vertices form one connected component.

# Explanation

# The graph starts with each vertex as a separate component.

# In each iteration:

# For every component, find the minimum-weight edge connecting it to another component.

# Add all these edges to the MST (since they’re the cheapest possible for each component).

# Merge the connected components.

# Repeat until only one component remains — that’s your MST.

# This algorithm is efficient for parallel processing and works in O(E log V) time.

class Edge:
    def __init__(self, src, dest, weight):
        self.src = src
        self.dest = dest
        self.weight = weight

class Graph:
    def __init__(self, vertices, edges):
        self.V = vertices
        self.edges = edges

    def find_parent(self, parent, vertex):
        if parent[vertex] != vertex:
            parent[vertex] = self.find_parent(parent, parent[vertex])
        return parent[vertex]
    
    def union(self, parent, rank, x, y):
        xroot = self.find_parent(parent, x)
        yroot = self.find_parent(parent, y)
        if rank[xroot] < rank[yroot]:
            parent[xroot] = yroot
        elif rank[xroot] > rank[yroot]:
            parent[yroot] = xroot
        else:
            parent[yroot] = xroot
            rank[xroot] += 1

    def boruvka_mst(self):
        parent = []
        rank = []
        cheapest = [-1] * self.V
        numTrees = self.V
        mst_weight = 0

        for node in range(self.V):
            parent.append(node)
            rank.append(0)

        print("Initial number of trees (components):", numTrees)

        while numTrees > 1:
            for i in range(self.V):
                cheapest[i] = -1

            for i in range(len(self.edges)):
                u, v, w = self.edges[i].src, self.edges[i].dest, self.edges[i].weight
                set1 = self.find_parent(parent, u)
                set2 = self.find_parent(parent, v)

                if set1 != set2:
                    if cheapest[set1] == -1 or self.edges[cheapest[set1]].weight > w:
                        cheapest[set1] = i
                    if cheapest[set2] == -1 or self.edges[cheapest[set2]].weight > w:
                        cheapest[set2] = i

            for node in range(self.V):
                if cheapest[node] != -1:
                    u = self.edges[cheapest[node]].src
                    v = self.edges[cheapest[node]].dest
                    w = self.edges[cheapest[node]].weight
                    set1 = self.find_parent(parent, u)
                    set2 = self.find_parent(parent, v)

                    if set1 != set2:
                        self.union(parent, rank, set1, set2)
                        print(f"Edge ({u}, {v}) with weight {w} added to the MST")
                        mst_weight += w
                        numTrees -= 1

        print("\nFinal MST weight:", mst_weight)

edges = [
    Edge(0, 1, 10),
    Edge(0, 2, 6),
    Edge(0, 3, 5),
    Edge(1, 3, 15),
    Edge(2, 3, 4)
]

g = Graph(4, edges)
g.boruvka_mst()


        
        