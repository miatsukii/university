graph = {
    'A' : ['B', 'D', 'E'],
    'B' : ['A', 'C', 'E'],
    'C' : ['B', 'E', 'F', 'G', 'H'],
    'D' : ['A', 'E'],
    'E' : ['A', 'B', 'C', 'D', 'F'],
    'F' : ['C', 'E', 'H'],
    'G' : ['C', 'H'],
    'H' : ['G', 'F', 'C'],
}
for node in graph:
    print("the neighbors of the node: ", node, graph[node])

initial_state = 'A'
goal_state = 'G'

print("Initial node: ", initial_state)
print("Goal node: ", goal_state)