graph = {
    'A' : ['B', 'D', 'E'],
    'B' : ['A', 'C', 'E'],
    'C' : ['B', 'E', 'F', 'G', 'H'],
    'D' : ['A', 'E'],
    'E' : ['A', 'B', 'C', 'D', 'F'],
    'F' : ['C', 'E', 'H'],
    'G' : ['C', 'H', 'I'],
    'H' : ['G', 'F', 'C', 'I', 'J'],
    'I' : ['G', 'H', 'J'],
    'J' : ['H', 'I'],
}

# graph = {
#     'A' : ['B', 'C'],
#     'B' : ['D', 'E'],
#     'C' : ['F', 'G'],
#     'D' : ['H', 'I'],
#     'E' : [],
#     'F' : ['J'],
#     'G' : [],
#     'H' : [],
#     'I' : [],
#     'J' : [],
# }

# def dfs(graph, start, visited):
#     if start not in visited:
#         print("Visiting:", start)
#         visited.add(start)
#         for neighbor in graph[start]:
#             dfs(graph, neighbor, visited)

def dfs(graph, start, goal, visited):
    visited.add(start)
    path.append(start)
    if start == goal:
        return path.copy()
    for neighbor in graph[start]:
        if neighbor not in visited:
            if dfs(graph, neighbor, goal, visited):
                return path.copy()
    return None

# def dfs_stack(graph, start):
#     visited = set()
#     stack = [start]
#     while stack:
#         node = stack.pop()
#         if node not in visited:
#             print("Visiting:", node)
#             visited.add(node)
#             for neighbor in reversed(graph[node]):
#                 if neighbor not in visited:
#                     stack.append(neighbor)

visited = set()
path = []
initial_state = 'A'
goal_state = 'G'
# dfs(graph, initial_state, visited)
print(dfs(graph, initial_state, goal_state, visited))
# dfs_stack(graph, initial_state)