public class DoublyLinkedList {
    static class Node {
        int data;
        Node prev, next;
        Node(int data) { this.data = data; }
    }

    private Node head, tail;

    public void insertFront(int val) {
        Node node = new Node(val);
        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
    }

    public void insertEnd(int val) {
        Node node = new Node(val);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    public void deleteValue(int val) {
        Node curr = head;
        while (curr != null && curr.data != val) curr = curr.next;
        if (curr == null) return;
        if (curr.prev != null) curr.prev.next = curr.next;
        else head = curr.next;
        if (curr.next != null) curr.next.prev = curr.prev;
        else tail = curr.prev;
    }

    public void printForward() {
        System.out.print("Forward:  ");
        for (Node c = head; c != null; c = c.next) System.out.print(c.data + " <-> ");
        System.out.println("null");
    }

    public void printBackward() {
        System.out.print("Backward: ");
        for (Node c = tail; c != null; c = c.prev) System.out.print(c.data + " <-> ");
        System.out.println("null");
    }

    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.insertEnd(20);
        dll.insertFront(10);
        dll.insertEnd(30);
        dll.insertEnd(40);
        dll.printForward();
        dll.printBackward();

        dll.deleteValue(30);
        System.out.println("After deleting 30:");
        dll.printForward();
    }
}
