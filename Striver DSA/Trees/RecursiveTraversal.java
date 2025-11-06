package Trees;

/*
 * There are two types of tree traversal:
 * 1. BFS (Breadth First Search)
 * 2. DFS (Depth First Search)
 */

/*
 * DFS
 * 
 * There are 3 types of DFS:
 * 1.Inorder: LEFT->ROOT->RIGHT
 * 2.Preorder: ROOT->LEFT->RIGHT
 * 3.PostOrder: LEFT->RIGHT->ROOT
 */

public class RecursiveTraversal {

    // PREorder Traversal [TC-> O(N) SC-> O(N)]
    private static void preorder(TreeNode root) {
        if (root == null)
            return;

        // Write code whatever you want to do with the root
        System.out.print(root.data + " ");

        // Do recursive calls for left and right subtree respectively
        preorder(root.left);
        preorder(root.right);
    }

    // INorder Traversal [TC-> O(N) SC-> O(N)]
    private static void inorder(TreeNode node) {
        if (node == null)
            return;

        // traversing left subtree
        inorder(node.left);

        // performing operations with root
        System.out.println(node.data);

        // traversing right subtree
        inorder(node.right);
    }

    // POSTorder Traversal [TC-> O(N) SC-> O(N)]
    private static void postorder(TreeNode node) {
        if (node == null)
            return;

        // traversing left subtree
        postorder(node.left);

        // traversing right subtree
        postorder(node.right);

        // performing operations with the data
        System.out.println(node.data);
    }

    public static void main(String[] args) {
        // ROOT->LEFT->RIGHT
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        root.left.left = new TreeNode(4);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        preorder(root);
        inorder(root);
        postorder(root);

    }
}
