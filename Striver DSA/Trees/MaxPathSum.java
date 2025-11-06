package Trees;

public class MaxPathSum {

    public static int maxPath(TreeNode root) {
        int maximum[] = new int[1];
        maximum[0] = Integer.MIN_VALUE;
        calcSum(root, maximum);
        return maximum[0];
    }

    static int calcSum(TreeNode root, int max[]) {
        if (root == null)
            return 0;

        int lh = Math.max(0, calcSum(root.left, max));// calculating left subtree sum, if sum is -ve we simply return 0
                                                      // instead of returning -ve value because that -ve value will not
                                                      // contribute to our MaxPathSum.

        int rh = Math.max(0, calcSum(root.right, max));// calculating right subtree sum, if sum is -ve we simply return
                                                       // 0 instead of returning -ve value because that -ve value will
                                                       // not contribute to our MaxPathSum.

        max[0] = Math.max(max[0], lh + rh + root.data);// taking maxSum out of both the nodes by comparing them.

        return root.data + Math.max(lh, rh);// it is necessary to know which subtree we took left or right that's why we
                                            // are taking maximum of both, then calculating height as usual but in this
                                            // we are also storing the node's value with its height
    }

}
