# Assignment 4: Graph Traversal and Representation System

## Dinmukhamed Tamdybek 

## Group SE-2512

## Project Overview

This project implements an undirected graph in Java using an adjacency list. A graph is a data structure made of vertices and edges. A vertex represents one node in the graph, and an edge represents a connection between two vertices.

The program demonstrates two common graph traversal algorithms:

- Breadth-First Search (BFS)
- Depth-First Search (DFS)

The experiment runs both algorithms on graphs with 10, 30, and 100 vertices, then compares their execution time using `System.nanoTime()`.

## Class Descriptions

### Vertex

`Vertex` represents one graph node. It stores a private `id` field, provides a getter, and overrides `toString()`.

### Edge

`Edge` represents a connection between two vertices. It stores a source vertex and a destination vertex. Because this project uses an undirected graph, each edge is treated as a two-way connection in the adjacency list.

### Graph

`Graph` stores vertices and edges. The main representation is an adjacency list, where each vertex id maps to a list of neighbor vertex ids.

Main methods:

- `addVertex(Vertex v)`
- `addEdge(int from, int to)`
- `printGraph()`
- `bfs(int start)`
- `dfs(int start)`

### Experiment

`Experiment` creates graphs of different sizes, runs BFS and DFS, measures execution time, and prints the final comparison table.

### Main

`Main` starts the program by creating an `Experiment`, running all tests, and printing the results.

## Algorithm Descriptions

### Breadth-First Search

BFS visits vertices level by level. It starts from one vertex, visits all direct neighbors first, then moves to the next level of neighbors. BFS uses a queue to control the traversal order.

Steps:

1. Add the start vertex to a queue.
2. Mark the start vertex as visited.
3. Remove the next vertex from the queue.
4. Add each unvisited neighbor to the queue.
5. Repeat until the queue is empty.

Use cases:

- Finding the shortest path in an unweighted graph
- Searching level by level
- Exploring nearby vertices first

Time complexity: `O(V + E)`, where `V` is the number of vertices and `E` is the number of edges.

### Depth-First Search

DFS follows one path as deeply as possible before backtracking. This implementation uses recursion.

Steps:

1. Visit the start vertex.
2. Mark it as visited.
3. Recursively visit each unvisited neighbor.
4. Backtrack when there are no more unvisited neighbors.

Use cases:

- Detecting connected components
- Topological-style exploration
- Solving path and maze problems

Time complexity: `O(V + E)`.

## Experimental Results

The exact time can change between runs because execution depends on the machine, JVM warm-up, and background processes.

| Vertices | Edges | BFS Time (ns) | DFS Time (ns) |
| ---: | ---: | ---: | ---: |
| 10 | 13 | 1264400 | 47300 |
| 30 | 43 | 90000 | 59700 |
| 100 | 148 | 244600 | 264600 |

## Analysis Questions

### How does graph size affect BFS and DFS performance?

As graph size increases, BFS and DFS usually take more time because they need to process more vertices and edges.

### Which traversal is faster in your experiments?

The faster traversal may vary between runs. Both algorithms have the same theoretical complexity, so small timing differences are usually caused by implementation details and runtime conditions.

### Do results match the expected complexity O(V + E)?

Yes. Both BFS and DFS visit each vertex once and inspect the adjacency list entries for the edges, so their expected complexity is `O(V + E)`.

### How does graph structure affect traversal order?

Traversal order depends on how vertices are connected and on the order of neighbors in the adjacency list. BFS explores by levels, while DFS follows one branch before backtracking.

### When is BFS preferred over DFS?

BFS is preferred when the shortest path in an unweighted graph is needed or when the graph should be explored level by level.

### What are the limitations of DFS?

DFS does not guarantee the shortest path. Recursive DFS can also cause stack overflow on very large or very deep graphs.

## Screenshot

![Results screenshot](docs/screenshots/results.png)



## Reflection

This assignment helped me understand how graphs can be represented in code and how an adjacency list stores connections efficiently. I also learned how traversal algorithms use a visited set to avoid processing the same vertex multiple times.

BFS and DFS solve similar graph exploration problems, but their behavior is different. BFS explores nearby vertices first using a queue, while DFS goes deep into one path using recursion. One challenge was making sure the undirected graph added edges in both directions while still keeping traversal output clear and readable.
