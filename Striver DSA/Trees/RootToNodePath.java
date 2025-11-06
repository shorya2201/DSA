package Trees;

import java.util.*;

//Root To Leaf Path 
public class RootToNodePath {
    static ArrayList<Integer> rootToNode(TreeNode root, int x) {
        ArrayList<Integer> arr = new ArrayList<>();
        if (root == null)
            return arr;
        getPath(root, arr, x);// calling function to store values to arraylist.
        return arr;
    }

    private static boolean getPath(TreeNode node, ArrayList<Integer> arr, int x) {
        // if during the recursion we get node as null, return false, so that it can
        // traverse back.
        if (node == null)
            return false;

        // add node value to the arraylist, as the node is not null otherwise we would
        // not reach here and will be traversed backward because we returned false in
        // above step.
        arr.add(node.data);

        // if the node value is equal to x, return true so that it can traverse backward
        // and keep transferring the true so that we get our path.
        if (node.data == x)
            return true;

        // following above step, if we get true from any of the left or right subtree,
        // it will keep returning true till root node. Because in previous step we
        // mentioned that if root value matches with x, return true and here we are
        // handling that true.
        if (getPath(node.left, arr, x) || getPath(node.right, arr, x))
            return true;

        // if the function has not returned true till now, then it means the node value
        // is not equal to x, and we will remove it from our arrayList.
        arr.remove(arr.size() - 1);

        // after removing that node from the list, return false, which will state or
        // indicate that, this node does not have the value we are searching for, we
        // have to search other subtree.
        return false;
    }
}
