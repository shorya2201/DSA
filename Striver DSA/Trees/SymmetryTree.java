package Trees;

public class SymmetryTree {
    public static boolean symmetricalTree(TreeNode root) {
        return root == null || helper(root.left, root.right);// Returns True if the root is null OR if the helper
                                                             // function return True.
    }

    private static boolean helper(TreeNode left, TreeNode right) {
        // If any of the node is null, it compares if the other node is also null or
        // not. Then return TRUE if both are equal or FALSE if both are different.
        if (left == null || right == null)
            return left == right;

        // If the data of node does not matches with the other, then it returns FALSE.
        // Otherwise TRUE if the data of both nodes are equal.
        if (left.data != right.data)
            return false;

        // Again calls respective left and right subtree RECURSIVELY.
        return helper(left.left, right.right) && helper(left.right, right.left);
    }

}
