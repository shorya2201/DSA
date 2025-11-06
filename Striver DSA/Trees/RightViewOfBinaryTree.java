package Trees;

import java.util.*;

public class RightViewOfBinaryTree {
    public static List<Integer> rightView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        preorder(root, result, 0);
        return result;
    }

    /*
     * Normal PreOrder -> Root-Left-Right
     * Reverse PreOrder -> Root-Right-Left
     */
    private static void preorder(TreeNode root, List<Integer> result, int depth) {
        if (root == null)
            return;
        // As we are traversing tree in REVERSE PreOrder,that's we will insert the root
        // only when the depth is equal to list's size. This will make sure that only
        // right node is inserted in the list & only when the right node is not present
        // and there is a left node at more depth, then only the left node is inserted.
        // This happens because like traversing right tree untill it gives null, then
        // going to left tree and if the left tree nodes are available at more depth,
        // then add it into our list.
        if (depth == result.size())
            result.add(root.data);
        // Reverse PreOrder
        preorder(root.right, result, depth + 1);
        preorder(root.left, result, depth + 1);
    }
}
