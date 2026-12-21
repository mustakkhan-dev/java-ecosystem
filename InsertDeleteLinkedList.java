public class InsertDeleteLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;

    public void insertFront(int value) {
        Node node = new Node(value);
        node.next = head;
        head = node;
    }

    public void insertEnd(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = node;
            return;
        }
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = node;
    }

    public void insertAt(int index, int value) {
        if (index <= 0 || head == null) {
            insertFront(value);
            return;
        }
        Node curr = head;
        for (int i = 0; i < index - 1 && curr.next != null; i++) {
            curr = curr.next;
        }
        Node node = new Node(value);
        node.next = curr.next;
        curr.next = node;
    }

    public boolean deleteValue(int value) {
        if (head == null) return false;
        if (head.data == value) {
            head = head.next;
            return true;
        }
        Node curr = head;
        while (curr.next != null && curr.next.data != value) {
            curr = curr.next;
        }
        if (curr.next == null) return false;
        curr.next = curr.next.next;
        return true;
    }

    public void display() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        InsertDeleteLinkedList list = new InsertDeleteLinkedList();
        list.insertEnd(10);
        list.insertEnd(30);
        list.insertFront(5);
        list.insertAt(2, 20);
        System.out.print("After inserts: ");
        list.display();

        list.deleteValue(20);
        System.out.print("After deleting 20: ");
        list.display();

        list.deleteValue(5);
        System.out.print("After deleting head (5): ");
        list.display();
    }
}
