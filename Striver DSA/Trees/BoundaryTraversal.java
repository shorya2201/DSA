package Trees;

import java.util.ArrayList;
import java.util.Collections;

//Traversing tree boundary in anti clockwise direction 
public class BoundaryTraversal {
    public static ArrayList<Integer> boundaryTraverse(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        if (root != null)
            result.add(root.data);// in every case root will be the first one to be inserted.
        getLeftBoundary(root, result);// adds left boundary
        getLeafNodes(root, result);// adds bootom nodes i.e. leaf nodes
        getRightBoundary(root, result);// adds right boundary
        return result;
    }

    static boolean isLeaf(TreeNode root) {
        if (root == null)// if root is null itself
            return false;

        return root.left == null && root.right == null;// returns true if both left and right child is null.
    }

    static void getLeftBoundary(TreeNode root, ArrayList<Integer> res) {
        TreeNode curr = root.left;// stores current node as we want to keep root intact

        while (curr != null) {// untill it reaches null because we are not backtracking this will be true when
                              // the curr reached the leaf node

            if (!isLeaf(curr))// insert only if it is not a leaf node because we made separate function to
                              // handle and insert leaf nodes.
                res.add(curr.data);

            if (curr.left != null)// traverse to the left child
                curr = curr.left;
            else// traverse to right if and only if the left child is null.
                curr = curr.right;
        }
    }

    static void getLeafNodes(TreeNode root, ArrayList<Integer> res) {
        if (isLeaf(root)) {
            res.add(root.data);// if it a leaf node insert it.
            return;
        }
        if (root.left != null)
            getLeafNodes(root.left, res);// if left child is not null, traverse to left
        if (root.right != null)
            getLeafNodes(root.right, res);// if right child is not null, traverse to right
    }

    static void getRightBoundary(TreeNode root, ArrayList<Integer> res) {
        TreeNode curr = root;

        ArrayList<Integer> temp = new ArrayList<>();// taking a separate list, as we have to reverse it in the end.

        while (curr != null) {// same logic as in left boundary
            if (!isLeaf(curr))
                temp.add(curr.data);
            if (curr.right != null)
                curr = curr.right;
            else
                curr = curr.left;
        }
        // Reverse the list as we have to store in anti-clockwise direction
        Collections.reverse(temp);
        // After reversal, add it to the result list.
        res.addAll(temp);
    }
}
