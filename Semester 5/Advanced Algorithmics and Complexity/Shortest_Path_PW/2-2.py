import networkx as nx
import matplotlib.pyplot as plt

# Step 1: Read the graph file
with open("graph.txt", "r") as file:

    n = int(file.readline())
    m = int(file.readline())

    # Step 2: Initialize adjacency list
    graph = [[] for _ in range(n)]

    # Create a directed graph
    G = nx.DiGraph()

    G.add_nodes_from(range(n))

    # Step 3: Read edges
    for i in range(m):

        u, v, w = map(int, file.readline().split())

        graph[u].append((v, w))

        G.add_edge(u, v, weight=w)


# Step 4: Print adjacency list
print("Number of vertices:", n)
print("Number of edges:", m)

print("\nAdjacency List:")

for u in range(n):

    print(u, ":", graph[u])


# Step 5: Draw the graph
pos = nx.spring_layout(G, seed=42)

nx.draw(
    G,
    pos,
    with_labels=True,
    node_color="lightblue",
    node_size=1200,
    font_size=12,
    font_weight="bold",
    arrows=True,
    arrowsize=20,
    edge_color="gray"
)

# Display edge weights
edge_labels = nx.get_edge_attributes(G, "weight")

nx.draw_networkx_edge_labels(
    G,
    pos,
    edge_labels=edge_labels,
    font_color="red",
    font_size=10
)

plt.title("Directed Weighted Graph")

plt.show()