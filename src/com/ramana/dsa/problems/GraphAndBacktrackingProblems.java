package com.ramana.dsa.problems;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/**
 * Graph traversal (DFS, BFS, Topological Sort) and Backtracking problems.
 */
public final class GraphAndBacktrackingProblems {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private GraphAndBacktrackingProblems() {
    }

    /**
     * LeetCode 200 - Number of Islands (DFS flood fill on a cloned grid).
     * Time: O(R * C), Space: O(R * C).
     */
    public static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int rows = grid.length;
        int cols = grid[0].length;
        char[][] copy = new char[rows][cols];
        for (int r = 0; r < rows; r++) {
            copy[r] = grid[r].clone();
        }

        int islands = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (copy[r][c] == '1') {
                    islands++;
                    sinkIsland(copy, r, c);
                }
            }
        }
        return islands;
    }

    private static void sinkIsland(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] != '1') {
            return;
        }
        grid[r][c] = '0';
        for (int[] d : DIRS) {
            sinkIsland(grid, r + d[0], c + d[1]);
        }
    }

    /**
     * LeetCode 997 - Find the Town Judge using net trust balance (in-degree minus out-degree).
     * Time: O(n + E), Space: O(n).
     */
    public static int findJudge(int n, int[][] trust) {
        int[] balance = new int[n + 1];
        for (int[] edge : trust) {
            balance[edge[0]]--;
            balance[edge[1]]++;
        }
        for (int person = 1; person <= n; person++) {
            if (balance[person] == n - 1) {
                return person;
            }
        }
        return -1;
    }

    /**
     * LeetCode 207 - Course Schedule (Kahn's BFS Topological Sort cycle detection).
     * Time: O(V + E), Space: O(V + E).
     */
    public static boolean canFinishCourses(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>(numCourses);
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] pair : prerequisites) {
            adj.get(pair[1]).add(pair[0]);
            inDegree[pair[0]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        int visited = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            visited++;
            for (int next : adj.get(course)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return visited == numCourses;
    }

    /**
     * LeetCode 994 - Rotting Oranges (Multi-source BFS).
     * Time: O(R * C), Space: O(R * C).
     */
    public static int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] copy = new int[rows][cols];
        Queue<int[]> queue = new ArrayDeque<>();
        int freshCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                copy[r][c] = grid[r][c];
                if (copy[r][c] == 2) {
                    queue.offer(new int[]{r, c});
                } else if (copy[r][c] == 1) {
                    freshCount++;
                }
            }
        }

        if (freshCount == 0) {
            return 0;
        }

        int minutes = 0;
        while (!queue.isEmpty() && freshCount > 0) {
            int levelSize = queue.size();
            minutes++;
            for (int i = 0; i < levelSize; i++) {
                int[] cell = queue.poll();
                for (int[] d : DIRS) {
                    int nr = cell[0] + d[0];
                    int nc = cell[1] + d[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && copy[nr][nc] == 1) {
                        copy[nr][nc] = 2;
                        freshCount--;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
        }
        return freshCount == 0 ? minutes : -1;
    }

    /**
     * LeetCode 39 - Combination Sum (Backtracking with sorted pruning).
     * Time: Exponential in target/minCandidate, Space: O(target/minCandidate) recursion depth.
     */
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        int[] sorted = candidates.clone();
        Arrays.sort(sorted);
        List<List<Integer>> result = new ArrayList<>();
        backtrackCombinations(sorted, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrackCombinations(
            int[] candidates,
            int remaining,
            int startIndex,
            List<Integer> current,
            List<List<Integer>> result
    ) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = startIndex; i < candidates.length; i++) {
            if (candidates[i] > remaining) {
                break;
            }
            current.add(candidates[i]);
            backtrackCombinations(candidates, remaining - candidates[i], i, current, result);
            current.remove(current.size() - 1);
        }
    }

    /**
     * LeetCode 46 - Permutations (Backtracking).
     * Time: O(n * n!), Space: O(n).
     */
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrackPermute(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private static void backtrackPermute(
            int[] nums,
            boolean[] used,
            List<Integer> current,
            List<List<Integer>> result
    ) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;
            current.add(nums[i]);
            backtrackPermute(nums, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    /**
     * LeetCode 210 - Course Schedule II (Returns valid topological order or empty array on cycle).
     * Time: O(V + E), Space: O(V + E).
     */
    public static int[] findCourseOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>(numCourses);
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] pair : prerequisites) {
            adj.get(pair[1]).add(pair[0]);
            inDegree[pair[0]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        int[] order = new int[numCourses];
        int idx = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            order[idx++] = course;
            for (int next : adj.get(course)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return idx == numCourses ? order : new int[0];
    }

    /**
     * LeetCode 547 - Number of Provinces using inline Union-Find with path compression.
     * Time: O(n^2 * alpha(n)), Space: O(n).
     */
    public static int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int provinces = n;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isConnected[i][j] == 1) {
                    int rootA = findRoot(parent, i);
                    int rootB = findRoot(parent, j);
                    if (rootA != rootB) {
                        parent[rootB] = rootA;
                        provinces--;
                    }
                }
            }
        }
        return provinces;
    }

    private static int findRoot(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = findRoot(parent, parent[x]);
        }
        return parent[x];
    }

    /**
     * LeetCode 130 - Surrounded Regions (Border-anchored DFS).
     * Time: O(R * C), Space: O(R * C).
     */
    public static void solveSurroundedRegions(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return;
        }
        int rows = board.length;
        int cols = board[0].length;
        for (int r = 0; r < rows; r++) {
            markSafe(board, r, 0);
            markSafe(board, r, cols - 1);
        }
        for (int c = 0; c < cols; c++) {
            markSafe(board, 0, c);
            markSafe(board, rows - 1, c);
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == '#') {
                    board[r][c] = 'O';
                }
            }
        }
    }

    private static void markSafe(char[][] board, int r, int c) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != 'O') {
            return;
        }
        board[r][c] = '#';
        for (int[] d : DIRS) {
            markSafe(board, r + d[0], c + d[1]);
        }
    }

    /**
     * LeetCode 797 - All Paths From Source to Target in a DAG.
     * Time: O(2^n * n), Space: O(n) recursion depth.
     */
    public static List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> paths = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        current.add(0);
        dfsPaths(graph, 0, graph.length - 1, current, paths);
        return paths;
    }

    private static void dfsPaths(
            int[][] graph,
            int node,
            int target,
            List<Integer> current,
            List<List<Integer>> paths
    ) {
        if (node == target) {
            paths.add(new ArrayList<>(current));
            return;
        }
        for (int next : graph[node]) {
            current.add(next);
            dfsPaths(graph, next, target, current, paths);
            current.remove(current.size() - 1);
        }
    }

    /**
     * LeetCode 51 - N-Queens (Backtracking with column and diagonal bit-tracking).
     * Time: O(n!), Space: O(n^2).
     */
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> solutions = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }
        backtrackQueens(0, n, new boolean[n], new boolean[2 * n], new boolean[2 * n], board, solutions);
        return solutions;
    }

    private static void backtrackQueens(
            int row,
            int n,
            boolean[] cols,
            boolean[] diag1,
            boolean[] diag2,
            char[][] board,
            List<List<String>> solutions
    ) {
        if (row == n) {
            List<String> snapshot = new ArrayList<>(n);
            for (char[] r : board) {
                snapshot.add(new String(r));
            }
            solutions.add(snapshot);
            return;
        }
        for (int col = 0; col < n; col++) {
            int d1 = row - col + n;
            int d2 = row + col;
            if (cols[col] || diag1[d1] || diag2[d2]) {
                continue;
            }
            cols[col] = diag1[d1] = diag2[d2] = true;
            board[row][col] = 'Q';
            backtrackQueens(row + 1, n, cols, diag1, diag2, board, solutions);
            board[row][col] = '.';
            cols[col] = diag1[d1] = diag2[d2] = false;
        }
    }

    /**
     * LeetCode 131 - Palindrome Partitioning.
     * Time: O(n * 2^n), Space: O(n).
     */
    public static List<List<String>> palindromePartition(String s) {
        List<List<String>> result = new ArrayList<>();
        backtrackPalindrome(s, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrackPalindrome(
            String s,
            int start,
            List<String> current,
            List<List<String>> result
    ) {
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {
                current.add(s.substring(start, end + 1));
                backtrackPalindrome(s, end + 1, current, result);
                current.remove(current.size() - 1);
            }
        }
    }

    private static boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    /**
     * LeetCode 841 - Keys and Rooms (DFS reachability).
     * Time: O(V + E), Space: O(V).
     */
    public static boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        visitRoom(rooms, 0, visited);
        for (boolean v : visited) {
            if (!v) return false;
        }
        return true;
    }

    private static void visitRoom(List<List<Integer>> rooms, int room, boolean[] visited) {
        visited[room] = true;
        for (int key : rooms.get(room)) {
            if (!visited[key]) visitRoom(rooms, key, visited);
        }
    }

    /**
     * LeetCode 695 - Max Area of Island.
     * Time: O(R * C), Space: O(R * C).
     */
    public static int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int[][] copy = new int[rows][cols];
        for (int r = 0; r < rows; r++) copy[r] = grid[r].clone();
        int best = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (copy[r][c] == 1) best = Math.max(best, islandAreaDfs(copy, r, c));
            }
        }
        return best;
    }

    private static int islandAreaDfs(int[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] != 1) return 0;
        grid[r][c] = 0;
        int area = 1;
        for (int[] d : DIRS) area += islandAreaDfs(grid, r + d[0], c + d[1]);
        return area;
    }

    /**
     * LeetCode 542 - 01 Matrix (Multi-source BFS distance to nearest 0).
     * Time: O(R * C), Space: O(R * C).
     */
    public static int[][] updateMatrixDistances(int[][] mat) {
        int rows = mat.length, cols = mat[0].length;
        int[][] dist = new int[rows][cols];
        Queue<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (mat[r][c] == 0) {
                    queue.offer(new int[]{r, c});
                } else {
                    dist[r][c] = -1;
                }
            }
        }
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] d : DIRS) {
                int nr = cell[0] + d[0], nc = cell[1] + d[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && dist[nr][nc] == -1) {
                    dist[nr][nc] = dist[cell[0]][cell[1]] + 1;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
        return dist;
    }

    /**
     * LeetCode 1020 - Number of Enclaves (boundary DFS).
     * Time: O(R * C), Space: O(R * C).
     */
    public static int numEnclaves(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int[][] copy = new int[rows][cols];
        for (int r = 0; r < rows; r++) copy[r] = grid[r].clone();
        for (int r = 0; r < rows; r++) {
            sinkIntLand(copy, r, 0);
            sinkIntLand(copy, r, cols - 1);
        }
        for (int c = 0; c < cols; c++) {
            sinkIntLand(copy, 0, c);
            sinkIntLand(copy, rows - 1, c);
        }
        int enclaves = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (copy[r][c] == 1) enclaves++;
            }
        }
        return enclaves;
    }

    private static void sinkIntLand(int[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] != 1) return;
        grid[r][c] = 0;
        for (int[] d : DIRS) sinkIntLand(grid, r + d[0], c + d[1]);
    }

    /**
     * LeetCode 1254 - Number of Closed Islands (0 = land, 1 = water).
     * Time: O(R * C), Space: O(R * C).
     */
    public static int closedIsland(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int[][] copy = new int[rows][cols];
        for (int r = 0; r < rows; r++) copy[r] = grid[r].clone();
        int closed = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (copy[r][c] == 0 && isClosedDfs(copy, r, c)) {
                    closed++;
                }
            }
        }
        return closed;
    }

    private static boolean isClosedDfs(int[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) return false;
        if (grid[r][c] == 1) return true;
        grid[r][c] = 1;
        boolean ok = true;
        for (int[] d : DIRS) ok &= isClosedDfs(grid, r + d[0], c + d[1]);
        return ok;
    }

    /**
     * LeetCode 733 - Flood Fill.
     * Time: O(R * C), Space: O(R * C).
     */
    public static int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int original = image[sr][sc];
        if (original != color) fillDfs(image, sr, sc, original, color);
        return image;
    }

    private static void fillDfs(int[][] image, int r, int c, int original, int color) {
        if (r < 0 || r >= image.length || c < 0 || c >= image[0].length || image[r][c] != original) return;
        image[r][c] = color;
        for (int[] d : DIRS) fillDfs(image, r + d[0], c + d[1], original, color);
    }

    /**
     * LeetCode 1306 - Jump Game III (BFS reachability to value 0).
     * Time: O(n), Space: O(n).
     */
    public static boolean canReachZero(int[] arr, int start) {
        boolean[] visited = new boolean[arr.length];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        visited[start] = true;
        while (!queue.isEmpty()) {
            int idx = queue.poll();
            if (arr[idx] == 0) return true;
            int forward = idx + arr[idx];
            if (forward < arr.length && !visited[forward]) {
                visited[forward] = true;
                queue.offer(forward);
            }
            int backward = idx - arr[idx];
            if (backward >= 0 && !visited[backward]) {
                visited[backward] = true;
                queue.offer(backward);
            }
        }
        return false;
    }

    /**
     * LeetCode 55 - Jump Game (Greedy farthest reach).
     * Time: O(n), Space: O(1).
     */
    public static boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) return false;
            maxReach = Math.max(maxReach, i + nums[i]);
        }
        return true;
    }

    /**
     * LeetCode 134 - Gas Station (Greedy circular tour).
     * Time: O(n), Space: O(1).
     */
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalTank = 0, currTank = 0, start = 0;
        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            totalTank += diff;
            currTank += diff;
            if (currTank < 0) {
                start = i + 1;
                currTank = 0;
            }
        }
        return totalTank >= 0 ? start : -1;
    }

    /**
     * LeetCode 435 - Non-overlapping Intervals (Greedy earliest end time).
     * Time: O(n log n), Space: O(1).
     */
    public static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int removals = 0;
        int prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < prevEnd) removals++;
            else prevEnd = intervals[i][1];
        }
        return removals;
    }

    /**
     * LeetCode 78 - Subsets (Power Set Backtracking).
     * Time: O(n * 2^n), Space: O(n).
     */
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrackSubsets(nums, 0, new ArrayList<>(), res);
        return res;
    }

    private static void backtrackSubsets(int[] nums, int start, List<Integer> curr, List<List<Integer>> res) {
        res.add(new ArrayList<>(curr));
        for (int i = start; i < nums.length; i++) {
            curr.add(nums[i]);
            backtrackSubsets(nums, i + 1, curr, res);
            curr.remove(curr.size() - 1);
        }
    }

    /**
     * LeetCode 90 - Subsets II (with duplicates).
     * Time: O(n * 2^n), Space: O(n).
     */
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        List<List<Integer>> res = new ArrayList<>();
        backtrackSubsetsDup(sorted, 0, new ArrayList<>(), res);
        return res;
    }

    private static void backtrackSubsetsDup(int[] nums, int start, List<Integer> curr, List<List<Integer>> res) {
        res.add(new ArrayList<>(curr));
        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) continue;
            curr.add(nums[i]);
            backtrackSubsetsDup(nums, i + 1, curr, res);
            curr.remove(curr.size() - 1);
        }
    }

    /**
     * LeetCode 40 - Combination Sum II (each candidate used at most once, deduplicated).
     * Time: O(2^n), Space: O(n).
     */
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int[] sorted = candidates.clone();
        Arrays.sort(sorted);
        List<List<Integer>> res = new ArrayList<>();
        backtrackComb2(sorted, target, 0, new ArrayList<>(), res);
        return res;
    }

    private static void backtrackComb2(
            int[] nums, int rem, int start, List<Integer> curr, List<List<Integer>> res) {
        if (rem == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }
        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) continue;
            if (nums[i] > rem) break;
            curr.add(nums[i]);
            backtrackComb2(nums, rem - nums[i], i + 1, curr, res);
            curr.remove(curr.size() - 1);
        }
    }

    /**
     * LeetCode 47 - Permutations II (unique permutations with duplicate elements).
     * Time: O(n * n!), Space: O(n).
     */
    public static List<List<Integer>> permuteUnique(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        List<List<Integer>> res = new ArrayList<>();
        backtrackPermuteUnique(sorted, new boolean[sorted.length], new ArrayList<>(), res);
        return res;
    }

    private static void backtrackPermuteUnique(
            int[] nums, boolean[] used, List<Integer> curr, List<List<Integer>> res) {
        if (curr.size() == nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i] || (i > 0 && nums[i] == nums[i - 1] && !used[i - 1])) continue;
            used[i] = true;
            curr.add(nums[i]);
            backtrackPermuteUnique(nums, used, curr, res);
            curr.remove(curr.size() - 1);
            used[i] = false;
        }
    }

    /**
     * LeetCode 17 - Letter Combinations of a Phone Number.
     * Time: O(4^n * n), Space: O(n).
     */
    public static List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.isEmpty()) return res;
        String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        backtrackPhone(digits, 0, new StringBuilder(), map, res);
        return res;
    }

    private static void backtrackPhone(
            String digits, int idx, StringBuilder sb, String[] map, List<String> res) {
        if (idx == digits.length()) {
            res.add(sb.toString());
            return;
        }
        String letters = map[digits.charAt(idx) - '0'];
        for (int i = 0; i < letters.length(); i++) {
            sb.append(letters.charAt(i));
            backtrackPhone(digits, idx + 1, sb, map, res);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    /**
     * LeetCode 22 - Generate Parentheses.
     * Time: O(4^n / sqrt(n)), Space: O(n).
     */
    public static List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrackParens(n, 0, 0, new StringBuilder(), res);
        return res;
    }

    private static void backtrackParens(int n, int open, int close, StringBuilder sb, List<String> res) {
        if (sb.length() == 2 * n) {
            res.add(sb.toString());
            return;
        }
        if (open < n) {
            sb.append('(');
            backtrackParens(n, open + 1, close, sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (close < open) {
            sb.append(')');
            backtrackParens(n, open, close + 1, sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    /**
     * LeetCode 37 - Sudoku Solver (Backtracking with row/col/box bitmasks).
     * Time: Exponential worst-case, fast pruning in practice, Space: O(1).
     */
    public static void solveSudoku(char[][] board) {
        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] boxes = new int[9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    int bit = 1 << (board[r][c] - '1');
                    rows[r] |= bit;
                    cols[c] |= bit;
                    boxes[(r / 3) * 3 + (c / 3)] |= bit;
                }
            }
        }
        solveSudokuDfs(board, 0, 0, rows, cols, boxes);
    }

    private static boolean solveSudokuDfs(
            char[][] board, int r, int c, int[] rows, int[] cols, int[] boxes) {
        if (r == 9) return true;
        int nextR = (c == 8) ? r + 1 : r;
        int nextC = (c == 8) ? 0 : c + 1;
        if (board[r][c] != '.') {
            return solveSudokuDfs(board, nextR, nextC, rows, cols, boxes);
        }
        int boxIdx = (r / 3) * 3 + (c / 3);
        for (int d = 0; d < 9; d++) {
            int bit = 1 << d;
            if ((rows[r] & bit) == 0 && (cols[c] & bit) == 0 && (boxes[boxIdx] & bit) == 0) {
                board[r][c] = (char) ('1' + d);
                rows[r] |= bit;
                cols[c] |= bit;
                boxes[boxIdx] |= bit;
                if (solveSudokuDfs(board, nextR, nextC, rows, cols, boxes)) return true;
                board[r][c] = '.';
                rows[r] &= ~bit;
                cols[c] &= ~bit;
                boxes[boxIdx] &= ~bit;
            }
        }
        return false;
    }
}
