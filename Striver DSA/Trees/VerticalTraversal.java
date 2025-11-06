package Trees;

import java.util.*;

// We have created a tuple because pair can store only 2 data objects, whereas
// tuple can store N data objects.
//Also we need to store 3 data in every tuple, which is traversing node,
//traversing vertical(x-axis) & traversing level(y-axis).
//TC-> O(NlogN)   [logN because we are also using and traversing PriorityQueue]    
//SC-> O(N)+O(N) [twice because we are also storing data inPriority Queue]
class Tuple {
    TreeNode node;
    int row;
    int col;

    Tuple(TreeNode _node, int _row, int _col) {
        node = _node;
        row = _row;
        col = _col;
    }
}

public class VerticalTraversal {
    public static List<List<Integer>> traverseVertical(TreeNode root) {
        // Created a Outer Tree map of Integer and treeMap, Inner TreeMap of Integer and
        // Priority queue.
        // 1. Outer TreeMap -> Used to store x-axis or vertical
        // 2. Inner TreeMap -> Used to store y-axis or level
        // 3. Priority Queue -> Since it is possible to have a clash of two elements
        // having
        // same vertical and level then to store them in sorted order we use priority
        // queue.
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
        // Here we created a tuple to store all 3 data together i.e. x-axis, y-axis and
        // node value. Order is according to tree which is going to store this data in a
        // sorted order.
        Queue<Tuple> queue = new LinkedList<Tuple>();
        queue.offer(new Tuple(root, 0, 0));// Insert root, with x-axis and y-axis -> 0
        while (!queue.isEmpty()) {
            Tuple tuple = queue.poll();// extract current tuple
            TreeNode node = tuple.node;// extract node from tuple
            int x = tuple.row;// get x-axis
            int y = tuple.col;// get y-axis

            // if map does not have current vertical(x-axis) then insert the vertical
            // without any value about node.
            // Means we insert a blank treeMap.
            if (!map.containsKey(x)) {
                map.put(x, new TreeMap<>());
            }
            // if map does not have current level(y-axis) on current vertical(x-axis), then
            // insert level on current vertical(x-axis) without any value about node.
            // Means we insert a blank Priority queue.
            if (!map.get(x).containsKey(y)) {
                map.get(x).put(y, new PriorityQueue<>());
            }

            // then insert current node value on respective current vertical and level.
            map.get(x).get(y).offer(node.data);

            // Traverse to left, kept storing new tuple everytime with node, vertical and
            // level.
            if (node.left != null) {
                queue.offer(new Tuple(node.left, x - 1, y + 1));
            }
            // Traverse to right, kept storing new tuple everytime with node, vertical and
            // level.
            if (node.right != null) {
                queue.offer(new Tuple(node.right, x + 1, y + 1));
            }
        }

        // Once the queue get empty, means we have stored whole tree value in the
        // TreeMap.

        // Create an ArrayList of ArrayList which will store the node's value
        List<List<Integer>> result = new ArrayList<>();
        // Traverse OUTER TREEMAP and with every iteration keep creating a new blank
        // arraylist.
        for (TreeMap<Integer, PriorityQueue<Integer>> value1 : map.values()) {
            result.add(new ArrayList<>());
            // Traverse INNER TREEMAP and with every iteration keep adding the node's value
            // by extracting it from Priority Queue, also while adding the node's value add
            // the value at the end of ArrayList.
            for (PriorityQueue<Integer> queue1 : value1.values()) {
                while (!queue.isEmpty()) {// just to make sure that if there are more than 1 element at same level, it
                                          // will still be executed.
                    System.out.println(queue1.peek());
                    result.get(result.size() - 1).add(queue1.poll());
                }
            }
        }
        return result;// Return the resulting ArrayList.
    }
}
