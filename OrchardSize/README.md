# Orchard Sizes

## Problem Statement

Given a matrix of characters where `'T'` marks a Tree and `'O'` marks empty ground, an orchard is a group of trees connected horizontally, vertically, or diagonally. The goal is to find the size of every orchard in the matrix.

**Example input:**
```
O T O O
O T O T
T T O T
O T O T
```
**Expected output:** `5, 3`

---

### Core Idea

If we imagine the matrix as a graph, then each `'T'` cell is a node, and edges connect it to all 8 neighbours that are also `'T'`. Finding orchards is same as finding **connected components** in this graph.

A single shared `boolean[][] visited` array is used. The outer loop scans every cell. When an unvisited `'T'` is found, it launches a recursive DFS that:
1. Marks the cell visited immediately (prevents re-entry).
2. Explores all 8 directions.
3. counts trees and returns it.

Each DFS call returns the complete size of one orchard.

### Why DFS over BFS here

Both DFS and BFS yield identical results. DFS was chosen because:
- **Less boilerplate** — no explicit queue to manage; the call stack serves as the final stack.
- For very large dense matrices, BFS can avoid stack-overflow risk by eliminating dependency on program's call stack.

### Direction Vectors

All 8 neighbours are encoded as two parallel arrays:

```java
int[] dr = {-1, -1, -1,  0, 0,  1, 1, 1};
int[] dc = {-1,  0,  1, -1, 1, -1, 0, 1};
```

This is a standard trick. Iterating `d` from 0 to 7 and applying `(r + dr[d], c + dc[d])` hits every diagonal, horizontal, and vertical neighbour without nested `if` chains.

### Walkthrough on the Example

```
     col: 0  1  2  3
row 0:    O  T  O  O
row 1:    O  T  O  T
row 2:    T  T  O  T
row 3:    O  T  O  T
```

- **First unvisited T** found at `(0,1)`. DFS explores:
  - `(0,1)` → visits `(1,1)` (directly below)
  - `(1,1)` → visits `(2,0)` (diagonal), `(2,1)` (below)
  - `(2,1)` → visits `(3,1)` (below)
  - No more unvisited `T` neighbours. **Orchard size = 5.**

- **Next unvisited T** found at `(1,3)`. DFS explores:
  - `(1,3)` → visits `(2,3)` (below)
  - `(2,3)` → visits `(3,3)` (below)
  - No more unvisited `T` neighbours. **Orchard size = 3.**

- All remaining cells are either `'O'` or already visited. Done.

---

## Complexity Analysis

| Dimension | Value | Reason |
|---|---|---|
| **Time** | O(rows × cols) | Every cell is visited at most once across all DFS calls |
| **Space** | O(rows × cols) | The `visited` array has recursion depth bounded by the orchard size. Worst case O(rows × cols) on a fully-connected matrix |

---
