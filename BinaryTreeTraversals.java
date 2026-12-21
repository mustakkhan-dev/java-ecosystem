import java.util.ArrayDeque;
import java.util.Queue;

public class BinaryTreeTraversals {
    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static void preorder(Node n) {
        if (n == null) return;
        System.out.print(n.data + " ");
        preorder(n.left);
        preorder(n.right);
    }

    static void inorder(Node n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print(n.data + " ");
        inorder(n.right);
    }

    static void postorder(Node n) {
        if (n == null) return;
        postorder(n.left);
        postorder(n.right);
        System.out.print(n.data + " ");
    }

    static void levelOrder(Node root) {
        if (root == null) return;
        Queue<Node> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            Node curr = q.poll();
            System.out.print(curr.data + " ");
            if (curr.left != null) q.offer(curr.left);
            if (curr.right != null) q.offer(curr.right);
        }
    }

    static int height(Node n) {
        if (n == null) return 0;
        return 1 + Math.max(height(n.left), height(n.right));
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        System.out.print("Preorder:    "); preorder(root); System.out.println();
        System.out.print("Inorder:     "); inorder(root); System.out.println();
        System.out.print("Postorder:   "); postorder(root); System.out.println();
        System.out.print("Level-order: "); levelOrder(root); System.out.println();
        System.out.println("Height:      " + height(root));
    }
}
