package Trees;

import java.util.*;

public class LevelOrderTraversal {

    static void bfs(TreeNode node) {
        Queue<TreeNode> queue = new LinkedList<>();
        ArrayList<Integer> result = new ArrayList<>();

        queue.offer(node);

        while (!queue.isEmpty()) {
            TreeNode n = queue.poll();
            if (n.left != null)
                queue.offer(n.left);
            if (n.right != null)
                queue.offer(n.right);
            result.add(n.data);
        }

        for (int a : result) {
            System.out.println(a + " ");
        }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        bfs(root);
    }

}
