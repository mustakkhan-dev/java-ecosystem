public class DetectCycleLinkedList {
    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    // Floyd's Tortoise and Hare Algorithm: O(n) time, O(1) space
    static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        a.next = b;
        b.next = c;
        c.next = d;

        System.out.println("Cycle before linking: " + hasCycle(a));
        d.next = b; // create cycle
        System.out.println("Cycle after linking:  " + hasCycle(a));
    }
}
