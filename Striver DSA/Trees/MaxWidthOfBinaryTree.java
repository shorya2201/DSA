package Trees;

public class MaxWidthOfBinaryTree {

    // DIAMETER OF BINARY TREE

    public static int findDiameter(TreeNode root) {
        int[] maximum = new int[1];// creating an array because it is pass by reference means its value if changed
                                   // in another function kept changed in it itself, whereas a if we used a
                                   // variable instead of the array, its value will not remain changed when it come
                                   // back to this function and was not able to return the value we changed in
                                   // another function.

        findHeight(root, maximum);
        return maximum[0];
    }

    static int findHeight(TreeNode root, int maximum[]) {
        if (root == null)
            return 0;

        int lh = findHeight(root.left, maximum);// calculating left subtree height
        int rh = findHeight(root.right, maximum);// calculating right subtree height

        maximum[0] = Math.max(maximum[0], lh + rh);// storing maximum length or combined height, also including the
                                                   // curve point. It will be calculated as left subtree height + right
                                                   // subtree height. After this we compare combined height with
                                                   // previous max value to get the diameter as max height.

        return 1 + Math.max(lh, rh);// calculating height of either tree i.e. left or right
    }
}
