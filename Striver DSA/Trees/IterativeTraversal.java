package Trees;

public class IterativeTraversal {
    /*
     * **PREORDER**
     * private static List<Integer> preorder(TreeNode node) {
     * Stack<TreeNode> st = new Stack<TreeNode>();
     * List<Integer> al = new ArrayList<>();
     * if (node == null)
     * return al;
     * st.push(node);
     * while (!st.isEmpty()) {
     * node = st.pop();
     * al.add(node.data);
     * if (node.right != null)
     * st.push(node.right);
     * if (node.left != null)
     * st.push(node.left);
     * }
     * return al;
     * }
     * 
     * **INORDER**
     * static List<Integer> inorder(TreeNode root){
     * List<Integer> al = new ArrayList<>();
     * Stack<TreeNode> st = new Stack<>();
     * TreeNode node = root;
     * while(true){
     * if(node!=null){
     * st.push(node);
     * node = node.left;
     * }else{
     * if(st.isEmpty()) break;
     * node = st.pop();
     * al.add(node.data);
     * node = node.right;
     * }
     * }
     * return al;
     * }
     * 
     * 
     * **POSTORDER**
     * static List<Integer> postorder(TreeNode root) {
     * Stack<TreeNode> st = new Stack<>();
     * List<Integer> al = new ArrayList<>();
     * TreeNode curr = root;
     * TreeNode temp = null;
     * while (curr != null || !st.isEmpty()) {
     * if (curr != null) {// if there is a left child
     * st.push(curr);// push into stack
     * curr = curr.left;// assign new left child if present
     * } else {// is left child is null
     * temp = st.peek().right;// assign the top stack element to its right child
     * if (temp == null) {// if there is no right child
     * temp = st.pop();
     * al.add(temp.data);// since both child is null, therefore pop & add into
     * result
     * while (!st.isEmpty() && temp == st.peek().right) {// untill there is a
     * element in stack && the temp
     * // matches to topmost element right child( used
     * // for continuously printing right elements)
     * temp = st.pop();
     * al.add(temp.data);
     * }
     * } else {
     * curr = temp;// if there is a right child then, assign curr to that child and
     * again check for
     * // left child presence
     * }
     * }
     * }
     * return al;
     * }
     * 
     * 
     */

    public static void main(String[] args) {

    }
}
