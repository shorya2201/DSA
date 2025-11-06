package Trees;

import java.util.*;

public class LeftViewOfBinaryTree {
    public static List<Integer> leftView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        preOrder(root, result, 0);
        return result;
    }

    private static void preOrder(TreeNode root, List<Integer> result, int depth) {
        if (root == null)
            return;
        // As we are traversing tree in PreOrder,that's we will insert the root
        // only when the depth is equal to list's size. This will make sure that only
        // right node is inserted in the list & only when the left node is not present
        // and there is a right node at more depth, then only the right node is
        // inserted.
        // This happens because like traversing left tree untill it gives null, then
        // going to right tree and if the right tree nodes are available at more depth,
        // then add it into our list.
        if (depth == result.size())
            result.add(root.data);

        preOrder(root.left, result, depth + 1);
        preOrder(root.right, result, depth + 1);
    }
}
