package Trees;

//Implementation of Vertical Order Traversal
import java.util.*;

//TC-> O(N)    SC-> O(N)
//Creating pair to store info about vertical and node.
class Pair {
    int vertical;
    TreeNode node;

    Pair(TreeNode node, int vertical) {
        this.node = node;
        this.vertical = vertical;
    }
}

public class BottomViewOfBinaryTree {
    public static List<Integer> bottomView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null)
            return result;
        Queue<Pair> queue = new LinkedList<>();
        Map<Integer, Integer> map = new TreeMap<>();
        queue.offer(new Pair(root, 0));// Inserts root in all cases
        while (!queue.isEmpty()) {
            Pair curr = queue.remove();// Extracts current pair
            int vertical = curr.vertical;
            TreeNode node = curr.node;
            // The Map Puts node based on vertical as key, it will automatically overrides
            // previous values, means we will always have last node value based on
            // verticals.
            map.put(vertical, node.data);
            if (node.left != null)
                queue.offer(new Pair(node.left, vertical - 1));
            if (node.right != null)
                queue.offer(new Pair(node.right, vertical + 1));
        }

        // Simply traversing over map values and storing them into arraylist.
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            result.add(entry.getValue());
        }
        return result;
    }
}
