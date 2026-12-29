import heapq
import time

def dijkstra(graph, source):

    n = len(graph)

    # Initialize distances
    dist = [float('inf')] * n
    dist[source] = 0

    # Priority queue
    pq = [(0, source)]

    while pq:

        current_dist, u = heapq.heappop(pq)

        if current_dist > dist[u]:
            continue

        # Visit neighbors
        for v, weight in graph[u]:

            new_dist = current_dist + weight

            if new_dist < dist[v]:

                dist[v] = new_dist

                heapq.heappush(
                    pq, (new_dist, v)
                )

    return dist

def bellman_ford(graph, source):

    n = len(graph)

    # Initialize distances
    dist = [float('inf')] * n
    dist[source] = 0

    # Relax all edges V-1 times
    for i in range(n - 1):

        updated = False

        for u in range(n):

            for v, weight in graph[u]:

                if dist[u] != float('inf'):

                    new_dist = dist[u] + weight

                    if new_dist < dist[v]:

                        dist[v] = new_dist
                        updated = True

        if not updated:
            break

    # Detect negative cycle
    for u in range(n):

        for v, weight in graph[u]:

            if dist[u] != float('inf'):

                if dist[u] + weight < dist[v]:
                    return None

    return dist

def floyd_warshall(graph):

    n = len(graph)

    # Initialize distance matrix
    dist = [[float('inf')] * n for _ in range(n)]

    # Distance from each vertex to itself
    for i in range(n):
        dist[i][i] = 0

    # Add direct edges
    for u in range(n):

        for v, weight in graph[u]:

            dist[u][v] = min(
                dist[u][v], weight
            )

    # Floyd-Warshall algorithm
    for k in range(n):

        for i in range(n):

            for j in range(n):

                if dist[i][k] != float('inf') and \
                   dist[k][j] != float('inf'):

                    new_dist = dist[i][k] + dist[k][j]

                    if new_dist < dist[i][j]:

                        dist[i][j] = new_dist

    # Check negative cycles
    for i in range(n):

        if dist[i][i] < 0:
            return None

    return dist

# Read graph from file
with open("graph.txt", "r") as file:

    n = int(file.readline())
    m = int(file.readline())

    graph = [[] for _ in range(n)]

    for _ in range(m):

        u, v, w = map(int, file.readline().split())

        graph[u].append((v, w))


# Choose source vertex
source = 0

# Run Dijkstra
dijkstra_result = dijkstra(graph, source)

# Run Bellman-Ford
bellman_result = bellman_ford(graph, source)

# Run Floyd-Warshall
floyd_result = floyd_warshall(graph)


# Display results
print("\nDijkstra Results:")
print(dijkstra_result)

print("\nBellman-Ford Results:")

if bellman_result is None:
    print("Negative cycle detected!")
else:
    print(bellman_result)


print("\nFloyd-Warshall Results:")

if floyd_result is None:
    print("Negative cycle detected!")
else:
    for row in floyd_result:
        print(row)

source = 0

# Dijkstra timing
start = time.perf_counter()
dijkstra(graph, source)
dijkstra_time = time.perf_counter() - start

# Bellman-Ford timing
start = time.perf_counter()
bellman_ford(graph, source)
bellman_time = time.perf_counter() - start

# Floyd-Warshall timing
start = time.perf_counter()
floyd_warshall(graph)
floyd_time = time.perf_counter() - start


print("\nExecution Time Comparison")

print("Dijkstra:", dijkstra_time, "seconds")
print("Bellman-Ford:", bellman_time, "seconds")
print("Floyd-Warshall:", floyd_time, "seconds")
