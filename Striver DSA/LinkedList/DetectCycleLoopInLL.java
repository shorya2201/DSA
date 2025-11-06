package LinkedList;

class Node {
    public int data;
    public Node next;

    Node() {
        this.data = 0;
        this.next = null;
    }

    Node(int data) {
        this.data = data;
        this.next = null;
    }

    Node(int data, Node next) {
        this.data = data;
        this.next = next;
    }
}

public class DetectCycleLoopInLL {
    public static void main(String[] args) {
        Node c = new Node(56, null);
        Node a = new Node(21, c);
        Node b = new Node(34, a);

        System.out.println(detectCycle(b));
    }

    public static boolean detectCycle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast)
                return true;
        }
        return false;
    }
}
