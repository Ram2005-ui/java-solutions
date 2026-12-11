# Java DSA Solutions

Java solutions for LeetCode DSA problems across core patterns, based on problems solved on my [LeetCode profile](https://leetcode.com/u/ramana2005/).

## Modules

- `src/com/ramana/dsa/problems/ArrayAndHashingProblems.java` - Arrays, hashing, prefix sums, matrix, intervals
- `src/com/ramana/dsa/problems/TwoPointersAndSlidingWindowProblems.java` - Two pointers, sliding window, monotonic deque
- `src/com/ramana/dsa/problems/BinarySearchAndStackProblems.java` - Binary search, monotonic stack, MinStack
- `src/com/ramana/dsa/problems/LinkedListAndTreeProblems.java` - Linked lists, binary trees, BST, traversals
- `src/com/ramana/dsa/problems/GraphAndBacktrackingProblems.java` - DFS/BFS, topological sort, Union-Find, greedy, backtracking
- `src/com/ramana/dsa/problems/DynamicProgrammingProblems.java` - 1D/2D DP, knapsack, LIS, stock, string DP
- `src/com/ramana/dsa/problems/BitManipulationAndMathProblems.java` - Bit manipulation and math

## Compile Check

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
```
