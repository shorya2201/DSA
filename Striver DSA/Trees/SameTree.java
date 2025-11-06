package Trees;

public class SameTree {
    public static boolean sameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null)
            return p == q;// if either of them is null, return if they are equal or not

        return p.data == q.data && sameTree(p.left, q.left) && sameTree(p.right, q.right);
        // goes to each node and checks if its value is equal or not, if
        // equal then it traverse to the left subtree both nodes simultaneously and then
        // traverse to the right node simultaneously.
    }
}
    