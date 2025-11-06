package Trees;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;

//Spiral Tree Traversal.
public class ZigZagTraversal {
    // It is same as BFS or level order Traversal. We just have to keep track of
    // when we are changing the level, and we are keeping track of each level using
    // a for loop which executes till the previous elements in the queue get
    // removed. When all elements got removed, it means we have traversed the whole
    // level and now we can decide wheather to reverse a list or not, on the basis
    // of flag.
    static ArrayList<ArrayList<Integer>> spiralTraversal(TreeNode root) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        if (root == null)
            return result;

        Queue<TreeNode> queue = new LinkedList<TreeNode>();

        queue.offer(root);// inserting root node because it is only node in topmost level.

        while (!queue.isEmpty()) {
            int flag = 0;
            int size = queue.size();
            ArrayList<Integer> al = new ArrayList<>();
            for (int i = 0; i < size; i++) {// we kept adding data untill the whole level is traversed in which we are
                                            // now. This helps us to keep track of when we are traversed a whole level
                                            // and after traversing the whole level we can check flag in order to
                                            // reverse a list or not.
                TreeNode node = queue.poll();

                al.add(node.data);
                if (node.left != null)
                    queue.offer(node.left);
                if (node.right != null)
                    queue.offer(node.right);

            }
            // we start flag with 0.
            // If flag is 1, reverse the list and then add it to the result list.
            if (flag != 0) {
                Collections.reverse(al);
                result.add(al);
                flag = 0;
            } else {// if flag is 0, add the list as it is, no need to reverse.
                result.add(al);
                flag = 1;
            }
        }
        return result;
    }

}
