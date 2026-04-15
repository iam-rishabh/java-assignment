# K Nodes in Binary Tree

## Problem Statement

Given the root of a binary tree and an integer `k`, recursively print all nodes at distance `k` from the root.

**Example tree:**
```
        1
       / \
      2   3
     / \ / \
    4  5 6  7
```

**Expected output:**
- `k = 0` → `[1]`
- `k = 1` → `[2, 3]`
- `k = 2` → `[4, 5, 6, 7]`
- `k = 3` → `[]`

---

### Core Idea

Nodes at distance `k` from root in simple terms means nodes that sit exactly `k` levels deep.

A single recursive DFS function handles this. At every node:
1. If the node is `null` → stop.
2. If `k == 0` → we are at the target level, add the node's value to the result.
3. Otherwise, recurse on the left child with `k-1`, then on the right child with `k-1`.

The call stack naturally tracks the current depth. No extra data structures are needed.

### Why Recursive DFS over Iterative

Both yield identical results. Recursion was chosen because:
- The recursive shape of the code aligns the recursive shape of the tree.
- The call stack by default tracks depth.

### Walkthrough on the Example (`k = 2`)

```
        1          ← depth 0
       / \
      2   3        ← depth 1
     / \ / \
    4  5 6  7      ← depth 2
```

- Start at `1`, `k = 2` → recurse left and right with `k = 1`.
- Reach `2`, `k = 1` → recurse left and right with `k = 0`.
- Reach `4`, `k = 0` → collect 4.
- Reach `5`, `k = 0` → collect 5.
- Back to `3`, `k = 1` → recurse left and right with `k = 0`.
- Reach `6`, `k = 0` → collect 6.
- Reach `7`, `k = 0` → collect 7.
- Result: `[4, 5, 6, 7]`.

---

## Complexity Analysis

| Dimension | Value | Reason |
|---|---|---|
| **Time** | O(n) | Every node is visited at most once across the entire traversal |
| **Space** | O(h) | Recursion depth is bounded by the height of the tree |

---

Output:
```
Nodes at distance 2: [4, 5, 6, 7]
```