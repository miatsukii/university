from collections import deque

initial_state = 'A'
goal_state = 'G'
visited = set()
path = []

#Q3

graph1 = {
    'A' : ['B', 'C'],
    'B' : ['D', 'E'],
    'C' : ['F', 'G'],
    'D' : ['H', 'I', 'E'],
    'E' : [],
    'F' : ['J', 'G'],
    'G' : [],
    'H' : [],
    'I' : [],
    'J' : []
}

graph = {
    'A' : ['B', 'C'],
    'B' : ['D', 'E'],
    'C' : ['F', 'G'],
    'D' : ['H', 'I'],
    'E' : [],
    'F' : ['J'],
    'G' : [],
    'H' : [],
    'I' : [],
    'J' : []
}

#Q1

# def bfs(graph, start, goal):
#     visited = set()
#     queue = deque([(start, [start])])
#     while queue:
#         node, path = queue.popleft()
#         if node not in visited:
#             visited.add(node)
#             if node == goal:
#                 return path
#             for neighbor in graph[node]:
#                 if neighbor not in visited:
#                     queue.append((neighbor, path + [neighbor]))
#     return None

# print("Shortest path:", bfs(graph, initial_state, goal_state))

#Q2

def bfs1(graph, start, goal):
    visited = set()
    queue = deque([(start, [start])])
    while queue:
        node, path = queue.popleft()
        if node not in visited:
            visited.add(node)
            print("Visited:", node)
            if node == goal:
                print("Shortest path bfs:", path,"\n")
                return path
            for neighbor in graph[node]:
                if neighbor not in visited:
                    queue.append((neighbor, path + [neighbor]))
    return None

print("cycles graph")
bfs1(graph1, initial_state, goal_state)
print("normal graph")
bfs1(graph, initial_state, goal_state)

#Q4

def dfs(graph, start, goal, visited):
    visited.add(start)
    print("Visited:", start)
    path.append(start)
    if start == goal:
        return path.copy()
    for neighbor in graph[start]:
        if neighbor not in visited:
            if dfs(graph, neighbor, goal, visited):
                return path.copy()
    return None

print("-------------------")
print("Shortest path dfs:", dfs(graph, initial_state, goal_state, visited), "\n")
bfs1(graph, initial_state, goal_state)