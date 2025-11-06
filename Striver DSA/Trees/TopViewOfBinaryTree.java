package Trees;

import java.util.*;

//Implements Vertical Traversal of Binary Tree
//TC-> O(N)    SC-> O(N)
//Create a Pair to store current node and current vertical(left to right) x-axis
class Pair {
    TreeNode node;
    int vertical;

    Pair(TreeNode _node, int _vertical) {
        node = _node;
        vertical = _vertical;
    }
}

public class TopViewOfBinaryTree {
    public static List<Integer> topView(TreeNode root) {
        List<Integer> result = new ArrayList<>();// Stores nodes
        if (root == null)// If given tree is null
            return result;

        Queue<Pair> queue = new LinkedList<>();// Stores info about current traversing node and vertical

        Map<Integer, Integer> map = new TreeMap<>();// Stores info we get from queue about node and vertical

        queue.offer(new Pair(root, 0));// Inserts root

        while (!queue.isEmpty()) {
            Pair curr = queue.remove();
            int vertical = curr.vertical;
            TreeNode node = curr.node;
            // if there is no element in the map, having current vertical. Because we only
            // want to store the first element of each vertical only.
            if (map.get(vertical) == null)
                map.put(vertical, node.data);
            // Then traverse to left and right child nodes, increasing and decreasing
            // verticals accordingly.
            if (node.left != null)
                queue.offer(new Pair(node.left, vertical - 1));
            if (node.right != null)
                queue.offer(new Pair(node.right, vertical + 1));
        }

        // Since we have first nodes of all the verticals, now we will extract them from
        // map using Map.EntrySet() feature.
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            result.add(entry.getValue());
        }
        return result;
    }
}
