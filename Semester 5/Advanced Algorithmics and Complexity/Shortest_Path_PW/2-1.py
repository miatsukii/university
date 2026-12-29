import random

def generate_graph(n, p, Wmin, Wmax, filename):

    # Validate parameters
    if n < 1:
        raise ValueError("n must be at least 1")

    if not 0 <= p <= 1:
        raise ValueError("p must be between 0 and 1")

    if Wmin > Wmax:
        raise ValueError("Wmin must be <= Wmax")

    # Calculate the approximate number of edges
    max_edges = n * (n - 1)
    m = round(p * max_edges)

    # Generate all possible directed edges
    possible_edges = []

    for u in range(n):
        for v in range(n):
            if u != v:
                possible_edges.append((u, v))

    # Randomly choose edges without duplicates
    selected_edges = random.sample(possible_edges, m)

    # Assign a random weight to each edge
    edges = []

    for u, v in selected_edges:
        w = random.randint(Wmin, Wmax)
        edges.append((u, v, w))

    # Write graph information to a file
    with open(filename, "w") as file:

        file.write(str(n) + "\n")
        file.write(str(m) + "\n")

        for u, v, w in edges:
            file.write(f"{u} {v} {w}\n")

    print("Graph generated successfully!")
    print("Number of vertices:", n)
    print("Number of edges:", m)

    return edges


# Example
n = int(input("Enter the number of vertices: "))
p = float(input("Enter the probability of an edge existing: "))
Wmin = int(input("Enter the minimum weight: "))
Wmax = int(input("Enter the maximum weight: "))

edges = generate_graph(
    n, p, Wmin, Wmax, "graph.txt"
)

print("Generated edges:")

for edge in edges:
    print(edge)