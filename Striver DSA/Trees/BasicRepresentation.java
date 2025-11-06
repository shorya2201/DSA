package Trees;


class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int data) {
        data = this.data;
    }
}

public class BasicRepresentation {
    static void Inorder(TreeNode node) {
        if (node == null)
            return;

        // traversing left subtree
        Inorder(node.left);

        // performing operations with root
        System.out.println(node.data);

        // traversing right subtree
        Inorder(node.right);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);
        // 1
        // 2 3 SOMETHING LIKE THIS WILLBE CREATED
        // 4
        Inorder(root);
    }
}