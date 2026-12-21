public class BalancedBinaryTreeCheck {
    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    // Returns -1 if unbalanced, otherwise height of subtree. O(n) time.
    static int checkHeight(Node node) {
        if (node == null) return 0;
        int left = checkHeight(node.left);
        if (left == -1) return -1;
        int right = checkHeight(node.right);
        if (right == -1) return -1;
        if (Math.abs(left - right) > 1) return -1;
        return 1 + Math.max(left, right);
    }

    static boolean isBalanced(Node root) {
        return checkHeight(root) != -1;
    }

    public static void main(String[] args) {
        Node balanced = new Node(1);
        balanced.left = new Node(2);
        balanced.right = new Node(3);
        balanced.left.left = new Node(4);

        Node skewed = new Node(1);
        skewed.left = new Node(2);
        skewed.left.left = new Node(3);

        System.out.println("Balanced tree? " + isBalanced(balanced));
        System.out.println("Skewed tree?   " + isBalanced(skewed));
    }
}
