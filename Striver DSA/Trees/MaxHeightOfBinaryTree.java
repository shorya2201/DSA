package Trees;

public class MaxHeightOfBinaryTree {

    //MAXIMUM DEPTH OF BINARY TREE

    static int maxDepth(TreeNode root) {
        if (root == null)
            return 0;

        int leftHeight = maxDepth(root.left);// calculate height of each left child. Simply delegates the task to its
                                             // left child which return 1+ max(prevReturnedLeftHeight ,
                                             // prevReturnedRightHeight)

        int rightHeight = maxDepth(root.right);// calculate height of each right child. Simply delegates the task to its
                                               // left child which return 1+ max(prevReturnedLeftHeight ,
                                               // prevReturnedRightHeight)

        return 1 + Math.max(leftHeight, rightHeight);// we do add 1 because we are not taking root in consideration
    }

    public static void main(String[] args) {

    }
}
