/**
 * LeetCode #543 - Diameter of Binary Tree
 * Difficulty: Easy
 *
 * Problem:
 * Given the root of a binary tree, return the length of the diameter of the tree.
 *
 * The diameter of a binary tree is the length of the longest path between any
 * two nodes in a tree. This path may or may not pass through the root.
 *
 * The length of a path between two nodes is represented by the number of edges
 * between them.
 *
 * Example 1:
 *         1
 *        / \
 *       2   3
 *      / \
 *     4   5
 *   Input: root = [1,2,3,4,5]
 *   Output: 3
 *   Explanation: 3 is the length of the path [4,2,1,3] or [5,2,1,3].
 *
 * Example 2:
 *   Input: root = [1,2]
 *   Output: 1
 *
 * Approach: Post-order DFS with a running maximum
 * - For each node, recursively compute the height of its left and right subtrees.
 * - The longest path passing through the current node has length
 *   leftHeight + rightHeight (in edges).
 * - Update a shared maximum with that candidate and return
 *   1 + max(leftHeight, rightHeight) as the height of the current subtree.
 *
 * Time Complexity : O(n)  every node is visited exactly once
 * Space Complexity: O(h)  recursion stack, h = height of tree (worst case O(n))
 */
public class Diameter_of_Binary_Tree {

    // ── TreeNode definition ───────────────────────────────────────────────────
    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // ── Solution ──────────────────────────────────────────────────────────────
    private int diameter;

    /**
     * Returns the length (number of edges) of the tree's diameter.
     *
     * @param root root of the binary tree
     * @return diameter length in edges
     */
    public int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        height(root);
        return diameter;
    }

    /**
     * Computes the height of a subtree while updating the global diameter.
     *
     * @param node current node
     * @return height of the subtree rooted at node (in nodes)
     */
    private int height(TreeNode node) {
        if (node == null) return 0;

        int leftHeight  = height(node.left);
        int rightHeight = height(node.right);

        // Longest path passing through this node (measured in edges).
        diameter = Math.max(diameter, leftHeight + rightHeight);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    // ── Driver ────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        Diameter_of_Binary_Tree sol = new Diameter_of_Binary_Tree();

        /*
         * Example 1:
         *         1
         *        / \
         *       2   3
         *      / \
         *     4   5
         * Expected diameter: 3
         */
        TreeNode root1 = new TreeNode(1);
        root1.left  = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.left  = new TreeNode(4);
        root1.left.right = new TreeNode(5);
        System.out.println("Example 1: " + sol.diameterOfBinaryTree(root1)); // 3

        /*
         * Example 2:
         *   1
         *  /
         * 2
         * Expected diameter: 1
         */
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        System.out.println("Example 2: " + sol.diameterOfBinaryTree(root2)); // 1

        /*
         * Edge case: single node
         * Expected diameter: 0
         */
        System.out.println("Example 3: " + sol.diameterOfBinaryTree(new TreeNode(1))); // 0

        /*
         * Edge case: empty tree
         * Expected diameter: 0
         */
        System.out.println("Example 4: " + sol.diameterOfBinaryTree(null)); // 0

        /*
         * Edge case: path tree
         *   1
         *    \
         *     2
         *      \
         *       3
         * Expected diameter: 2
         */
        TreeNode root5 = new TreeNode(1);
        root5.right = new TreeNode(2);
        root5.right.right = new TreeNode(3);
        System.out.println("Example 5: " + sol.diameterOfBinaryTree(root5)); // 2
    }
}
