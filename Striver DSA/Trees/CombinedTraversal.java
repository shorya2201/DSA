package Trees;

import java.util.ArrayList;
import java.util.Stack;

class Pair {
    int num;
    TreeNode node;

    Pair(TreeNode node, int num) {
        this.num = num;
        this.node = node;
    }
}

public class CombinedTraversal {

    static void combinedTraversal(TreeNode node) {
        Stack<Pair> st = new Stack<Pair>();
        ArrayList<Integer> pre = new ArrayList<>();
        ArrayList<Integer> in = new ArrayList<>();
        ArrayList<Integer> post = new ArrayList<>();
        st.push(new Pair(node, 1));
        while (!st.isEmpty()) {
            Pair curr = st.pop();

            if (curr.num == 1) {
                pre.add(curr.node.data);
                curr.num++;
                st.push(curr);

                if (curr.node.left != null)
                    st.push(new Pair(curr.node.left, 1));

            } else if (curr.num == 2) {
                in.add(curr.node.data);
                curr.num++;
                st.push(curr);

                if (curr.node.right != null)
                    st.push(new Pair(curr.node.right, 1));

            } else {
                post.add(curr.node.data);
            }
        }

        System.out.print("PreOrder Traversal is: ");
        for (int i : pre)
            System.out.print(i + " ");

        System.out.println();

        System.out.print("InOrder Traversal is: ");
        for (int i : in)
            System.out.print(i + " ");

        System.out.println();

        System.out.print("PostOrder Traversal is: ");
        for (int i : post)
            System.out.print(i + " ");

    }

    public static void main(String[] args) {

    }
}
