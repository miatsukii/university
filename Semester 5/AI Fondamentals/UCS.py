import heapq
from collections import deque

initial_state = 'A'
goal_state = 'G'

graph = {
    'A' : [('B', 2), ('D', 5), ('E', 3)],
    'B' : [('A', 4), ('C', 2), ('E', 9)],
    'C' : [('B',11), ('E', 4), ('F', 6), ('G', 12), ('H', 7)],
    'D' : [('A', 1), ('E', 3)],
    'E' : [('A', 5), ('B', 17), ('C', 3), ('D', 8), ('F', 1)],
    'F' : [('C', 3), ('E', 3), ('H', 1)],
    'G' : [('C', 9), ('H', 4), ('I', 3)],
    'H' : [('G', 5), ('F', 7), ('C', 20), ('I', 2), ('J', 4)],
    'I' : [('G', 5), ('H', 4), ('J', 13)],
    'J' : [('H', 4), ('I', 8)],
}

#Q3

def ucs(graph, start, goal):
    priority_queue = [(0, start, [start])]
    visited = set()
    order = []
    while priority_queue:
        cost, node, path = heapq.heappop(priority_queue)
        if node not in visited:
            visited.add(node)
            order.append(node)
            if node == goal:
                return path, cost, order
            for neighbor, weight in graph[node]:
                if neighbor not in visited:
                    new_cost = cost + weight
                    new_path = path + [neighbor]
                    heapq.heappush(priority_queue, (new_cost, neighbor, new_path))
    return None, float("inf"), order

def bfs1(graph, start, goal):
    visited = set()
    queue = deque([(start, [start])])
    while queue:
        node, path = queue.popleft()
        if node not in visited:
            visited.add(node)
            if node == goal:
                print("Shortest path bfs:", path,"\n")
                return path,cost
            for neighbor, weight in graph[node]:
                if neighbor not in visited:
                    queue.append((neighbor, path + [neighbor]))
    return None

path, cost, order = ucs(graph, initial_state, goal_state)
print("Shortest path ufs:", path)
print("Total cost:", cost)
print("The order:", order)
print("\n")
bfs1(graph, initial_state, goal_state)