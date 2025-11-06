package Trees;

public class CheckBalancedBinaryTree {

    public static boolean balancedTree(TreeNode root) {
        return calcHeight(root) != -1; // if func return -1 it means difference is greater than 1, hence it is not a
                                       // balanced binary tree. If it return anything other than -1, then it is a
                                       // binary tree as its height can only be 0 or 1, because we already handled a
                                       // situation where it returns -1 if height is above 1.
    }

    static int calcHeight(TreeNode root) {
        if (root == null)
            return 0;

        int lh = calcHeight(root.left);// calculate left subtree height
        int rh = calcHeight(root.right);// calcualte right subtree height

        if (lh == -1 || rh == -1)// if any subtree returns -1 due to height check, it will return -1. We write
                                 // this code above the below snippet is because we want to check it for current
                                 // root, if we write it after the below snippet then it will return the
                                 // height of subtree not the root.
            return -1;

        if (Math.abs(lh - rh) > 1)// if at any point the height diff is greater than 1, it will return -1. Which
                                  // will be handled by above code which check height for root.
            return -1;

        return 1 + Math.max(lh, rh);// calculating height. Recurrance relation
    }
}