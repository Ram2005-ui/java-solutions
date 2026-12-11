package com.ramana.dsa.problems;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/**
 * Linked List and Binary Tree / BST traversal and structural problems.
 */
public final class LinkedListAndTreeProblems {

    public static final class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    private LinkedListAndTreeProblems() {
    }

    /**
     * LeetCode 206 - Reverse Linked List iteratively.
     * Time: O(n), Space: O(1).
     */
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    /**
     * LeetCode 142 - Linked List Cycle II (Floyd's Tortoise and Hare).
     * Time: O(n), Space: O(1).
     */
    public static ListNode detectCycleStart(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                ListNode entry = head;
                while (entry != slow) {
                    entry = entry.next;
                    slow = slow.next;
                }
                return entry;
            }
        }
        return null;
    }

    /**
     * LeetCode 144 - Binary Tree Preorder Traversal (Iterative).
     * Time: O(n), Space: O(h).
     */
    public static List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.add(node.val);
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }
        return result;
    }

    /**
     * LeetCode 145 - Binary Tree Postorder Traversal (Iterative).
     * Time: O(n), Space: O(h).
     */
    public static List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.add(node.val);
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        Collections.reverse(result);
        return result;
    }

    /**
     * LeetCode 102 - Binary Tree Level Order Traversal (BFS).
     * Time: O(n), Space: O(w) where w is max tree width.
     */
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) {
            return levels;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            levels.add(level);
        }
        return levels;
    }

    /**
     * LeetCode 236 - Lowest Common Ancestor of a Binary Tree.
     * Time: O(n), Space: O(h).
     */
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }

    /**
     * LeetCode 98 - Validate Binary Search Tree using strict min/max value bounds.
     * Time: O(n), Space: O(h).
     */
    public static boolean isValidBST(TreeNode root) {
        return validateBst(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validateBst(TreeNode node, long minExclusive, long maxExclusive) {
        if (node == null) {
            return true;
        }
        if (node.val <= minExclusive || node.val >= maxExclusive) {
            return false;
        }
        return validateBst(node.left, minExclusive, node.val)
                && validateBst(node.right, node.val, maxExclusive);
    }

    /**
     * LeetCode 94 - Binary Tree Inorder Traversal (Iterative).
     * Time: O(n), Space: O(h).
     */
    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            result.add(curr.val);
            curr = curr.right;
        }
        return result;
    }

    /**
     * LeetCode 105 - Construct Binary Tree from Preorder and Inorder Traversal.
     * Time: O(n), Space: O(n).
     */
    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> inorderIndex = new HashMap<>(inorder.length * 2);
        for (int i = 0; i < inorder.length; i++) {
            inorderIndex.put(inorder[i], i);
        }
        return buildTreeHelper(preorder, new int[]{0}, 0, inorder.length - 1, inorderIndex);
    }

    private static TreeNode buildTreeHelper(
            int[] preorder,
            int[] preIdx,
            int inLeft,
            int inRight,
            Map<Integer, Integer> inorderIndex
    ) {
        if (inLeft > inRight) {
            return null;
        }
        int rootVal = preorder[preIdx[0]++];
        TreeNode root = new TreeNode(rootVal);
        int mid = inorderIndex.get(rootVal);
        root.left = buildTreeHelper(preorder, preIdx, inLeft, mid - 1, inorderIndex);
        root.right = buildTreeHelper(preorder, preIdx, mid + 1, inRight, inorderIndex);
        return root;
    }

    /**
     * LeetCode 124 - Binary Tree Maximum Path Sum.
     * Time: O(n), Space: O(h).
     */
    public static int maxPathSum(TreeNode root) {
        int[] globalMax = {Integer.MIN_VALUE};
        maxGain(root, globalMax);
        return globalMax[0];
    }

    private static int maxGain(TreeNode node, int[] globalMax) {
        if (node == null) {
            return 0;
        }
        int leftGain = Math.max(0, maxGain(node.left, globalMax));
        int rightGain = Math.max(0, maxGain(node.right, globalMax));
        globalMax[0] = Math.max(globalMax[0], node.val + leftGain + rightGain);
        return node.val + Math.max(leftGain, rightGain);
    }

    /**
     * LeetCode 19 - Remove Nth Node From End of List (One-pass Two Pointers).
     * Time: O(n), Space: O(1).
     */
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode fast = dummy;
        ListNode slow = dummy;
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }

    /**
     * LeetCode 21 - Merge Two Sorted Lists.
     * Time: O(m + n), Space: O(1).
     */
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }
        tail.next = (list1 != null) ? list1 : list2;
        return dummy.next;
    }

    /**
     * LeetCode 143 - Reorder List (L0 -> Ln -> L1 -> Ln-1 ...).
     * Time: O(n), Space: O(1).
     */
    public static void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode second = reverseList(slow.next);
        slow.next = null;

        ListNode first = head;
        while (second != null) {
            ListNode tmp1 = first.next;
            ListNode tmp2 = second.next;
            first.next = second;
            second.next = tmp1;
            first = tmp1;
            second = tmp2;
        }
    }

    /**
     * LeetCode 876 - Middle of the Linked List.
     * Time: O(n), Space: O(1).
     */
    public static ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    /**
     * LeetCode 234 - Palindrome Linked List.
     * Time: O(n), Space: O(1).
     */
    public static boolean isPalindromeList(ListNode head) {
        if (head == null || head.next == null) return true;
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode rev = reverseList(slow);
        ListNode p1 = head, p2 = rev;
        while (p2 != null) {
            if (p1.val != p2.val) return false;
            p1 = p1.next;
            p2 = p2.next;
        }
        return true;
    }

    /**
     * LeetCode 328 - Odd Even Linked List.
     * Time: O(n), Space: O(1).
     */
    public static ListNode oddEvenList(ListNode head) {
        if (head == null) return null;
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }

    /**
     * LeetCode 61 - Rotate List to the right by k places.
     * Time: O(n), Space: O(1).
     */
    public static ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) return head;
        int len = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            len++;
        }
        k %= len;
        if (k == 0) return head;
        tail.next = head;
        int stepsToNewTail = len - k;
        ListNode newTail = tail;
        while (stepsToNewTail-- > 0) {
            newTail = newTail.next;
        }
        ListNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }

    /**
     * LeetCode 2 - Add Two Numbers represented as reversed linked lists.
     * Time: O(max(m, n)), Space: O(max(m, n)).
     */
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) { sum += l1.val; l1 = l1.next; }
            if (l2 != null) { sum += l2.val; l2 = l2.next; }
            carry = sum / 10;
            tail.next = new ListNode(sum % 10);
            tail = tail.next;
        }
        return dummy.next;
    }

    /**
     * LeetCode 24 - Swap Nodes in Pairs.
     * Time: O(n), Space: O(1).
     */
    public static ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = first.next;
            first.next = second.next;
            second.next = first;
            prev.next = second;
            prev = first;
        }
        return dummy.next;
    }

    /**
     * LeetCode 160 - Intersection of Two Linked Lists.
     * Time: O(m + n), Space: O(1).
     */
    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a;
    }

    /**
     * LeetCode 104 - Maximum Depth of Binary Tree.
     * Time: O(n), Space: O(h).
     */
    public static int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    /**
     * LeetCode 100 - Same Tree.
     * Time: O(n), Space: O(h).
     */
    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) return p == q;
        return p.val == q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    /**
     * LeetCode 101 - Symmetric Tree.
     * Time: O(n), Space: O(h).
     */
    public static boolean isSymmetric(TreeNode root) {
        return root == null || isMirror(root.left, root.right);
    }

    private static boolean isMirror(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.val == b.val && isMirror(a.left, b.right) && isMirror(a.right, b.left);
    }

    /**
     * LeetCode 226 - Invert Binary Tree.
     * Time: O(n), Space: O(h).
     */
    public static TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode tmp = root.left;
        root.left = invertTree(root.right);
        root.right = invertTree(tmp);
        return root;
    }

    /**
     * LeetCode 543 - Diameter of Binary Tree.
     * Time: O(n), Space: O(h).
     */
    public static int diameterOfBinaryTree(TreeNode root) {
        int[] diameter = {0};
        depthForDiameter(root, diameter);
        return diameter[0];
    }

    private static int depthForDiameter(TreeNode node, int[] diameter) {
        if (node == null) return 0;
        int left = depthForDiameter(node.left, diameter);
        int right = depthForDiameter(node.right, diameter);
        diameter[0] = Math.max(diameter[0], left + right);
        return 1 + Math.max(left, right);
    }

    /**
     * LeetCode 110 - Balanced Binary Tree (bottom-up height check).
     * Time: O(n), Space: O(h).
     */
    public static boolean isBalanced(TreeNode root) {
        return balancedHeight(root) != -1;
    }

    private static int balancedHeight(TreeNode node) {
        if (node == null) return 0;
        int left = balancedHeight(node.left);
        if (left == -1) return -1;
        int right = balancedHeight(node.right);
        if (right == -1 || Math.abs(left - right) > 1) return -1;
        return 1 + Math.max(left, right);
    }

    /**
     * LeetCode 103 - Binary Tree Zigzag Level Order Traversal.
     * Time: O(n), Space: O(w).
     */
    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        boolean leftToRight = true;
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            if (!leftToRight) Collections.reverse(level);
            result.add(level);
            leftToRight = !leftToRight;
        }
        return result;
    }

    /**
     * LeetCode 199 - Binary Tree Right Side View.
     * Time: O(n), Space: O(w).
     */
    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> view = new ArrayList<>();
        if (root == null) return view;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (i == size - 1) view.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }
        return view;
    }

    /**
     * LeetCode 106 - Construct Binary Tree from Inorder and Postorder Traversal.
     * Time: O(n), Space: O(n).
     */
    public static TreeNode buildTreeFromInorderPostorder(int[] inorder, int[] postorder) {
        Map<Integer, Integer> inorderIdx = new HashMap<>(inorder.length * 2);
        for (int i = 0; i < inorder.length; i++) {
            inorderIdx.put(inorder[i], i);
        }
        return buildPostHelper(postorder, new int[]{postorder.length - 1}, 0, inorder.length - 1, inorderIdx);
    }

    private static TreeNode buildPostHelper(
            int[] postorder, int[] postIdx, int left, int right, Map<Integer, Integer> inorderIdx) {
        if (left > right) return null;
        int val = postorder[postIdx[0]--];
        TreeNode root = new TreeNode(val);
        int mid = inorderIdx.get(val);
        root.right = buildPostHelper(postorder, postIdx, mid + 1, right, inorderIdx);
        root.left = buildPostHelper(postorder, postIdx, left, mid - 1, inorderIdx);
        return root;
    }

    /**
     * LeetCode 114 - Flatten Binary Tree to Linked List in-place (Morris-style).
     * Time: O(n), Space: O(1).
     */
    public static void flattenBinaryTree(TreeNode root) {
        TreeNode curr = root;
        while (curr != null) {
            if (curr.left != null) {
                TreeNode pred = curr.left;
                while (pred.right != null) {
                    pred = pred.right;
                }
                pred.right = curr.right;
                curr.right = curr.left;
                curr.left = null;
            }
            curr = curr.right;
        }
    }

    /**
     * LeetCode 235 - Lowest Common Ancestor of a Binary Search Tree.
     * Time: O(h), Space: O(1).
     */
    public static TreeNode lowestCommonAncestorBst(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode curr = root;
        while (curr != null) {
            if (p.val < curr.val && q.val < curr.val) curr = curr.left;
            else if (p.val > curr.val && q.val > curr.val) curr = curr.right;
            else return curr;
        }
        return null;
    }

    /**
     * LeetCode 508 - Most Frequent Subtree Sum.
     * Time: O(n), Space: O(n).
     */
    public static int[] findFrequentTreeSum(TreeNode root) {
        Map<Integer, Integer> counts = new HashMap<>();
        int[] maxFreq = {0};
        subtreeSumDfs(root, counts, maxFreq);
        List<Integer> res = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == maxFreq[0]) {
                res.add(entry.getKey());
            }
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }

    private static int subtreeSumDfs(TreeNode node, Map<Integer, Integer> counts, int[] maxFreq) {
        if (node == null) return 0;
        int sum = node.val + subtreeSumDfs(node.left, counts, maxFreq) + subtreeSumDfs(node.right, counts, maxFreq);
        int freq = counts.merge(sum, 1, Integer::sum);
        maxFreq[0] = Math.max(maxFreq[0], freq);
        return sum;
    }
}
