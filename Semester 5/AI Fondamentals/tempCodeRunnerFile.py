def bfs(graph, start, goal):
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