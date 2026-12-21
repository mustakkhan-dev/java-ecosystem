public class CircularLinkedList {
    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    private Node tail;

    public void insertEnd(int val) {
        Node node = new Node(val);
        if (tail == null) {
            tail = node;
            tail.next = tail;
        } else {
            node.next = tail.next;
            tail.next = node;
            tail = node;
        }
    }

    public void deleteValue(int val) {
        if (tail == null) return;
        Node prev = tail;
        Node curr = tail.next;
        do {
            if (curr.data == val) {
                if (curr == tail && curr.next == tail) {
                    tail = null;
                } else {
                    prev.next = curr.next;
                    if (curr == tail) tail = prev;
                }
                return;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != tail.next);
    }

    public void display() {
        if (tail == null) {
            System.out.println("Empty circular list");
            return;
        }
        Node curr = tail.next;
        System.out.print("Circular: ");
        do {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        } while (curr != tail.next);
        System.out.println("(back to " + tail.next.data + ")");
    }

    public static void main(String[] args) {
        CircularLinkedList cll = new CircularLinkedList();
        cll.insertEnd(10);
        cll.insertEnd(20);
        cll.insertEnd(30);
        cll.display();

        cll.deleteValue(20);
        cll.display();
    }
}
