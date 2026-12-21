import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanCoding {
    static class Node {
        char ch;
        int freq;
        Node left, right;

        Node(char ch, int freq, Node left, Node right) {
            this.ch = ch;
            this.freq = freq;
            this.left = left;
            this.right = right;
        }

        boolean isLeaf() {
            return left == null && right == null;
        }
    }

    static Map<Character, String> buildCodes(Map<Character, Integer> freqMap) {
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.freq));
        freqMap.forEach((ch, freq) -> pq.offer(new Node(ch, freq, null, null)));

        while (pq.size() > 1) {
            Node a = pq.poll();
            Node b = pq.poll();
            pq.offer(new Node('\0', a.freq + b.freq, a, b));
        }

        Map<Character, String> codes = new HashMap<>();
        if (!pq.isEmpty()) assignCodes(pq.peek(), "", codes);
        return codes;
    }

    private static void assignCodes(Node node, String prefix, Map<Character, String> codes) {
        if (node.isLeaf()) {
            codes.put(node.ch, prefix.isEmpty() ? "0" : prefix);
            return;
        }
        assignCodes(node.left, prefix + "0", codes);
        assignCodes(node.right, prefix + "1", codes);
    }

    public static void main(String[] args) {
        String text = "java huffman coding";
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.toCharArray()) freq.merge(c, 1, Integer::sum);

        Map<Character, String> codes = buildCodes(freq);
        System.out.println("Huffman Codes:");
        codes.forEach((ch, code) -> System.out.printf("  '%c' -> %s%n", ch, code));

        StringBuilder encoded = new StringBuilder();
        for (char c : text.toCharArray()) encoded.append(codes.get(c));
        System.out.println("Encoded length (bits): " + encoded.length());
    }
}
