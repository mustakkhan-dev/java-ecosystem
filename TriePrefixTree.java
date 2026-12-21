public class TriePrefixTree {
    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord;
    }

    private final TrieNode root = new TrieNode();

    public void insert(String word) {
        TrieNode curr = root;
        for (char ch : word.toLowerCase().toCharArray()) {
            int idx = ch - 'a';
            if (curr.children[idx] == null) curr.children[idx] = new TrieNode();
            curr = curr.children[idx];
        }
        curr.isWord = true;
    }

    public boolean search(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isWord;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    private TrieNode findNode(String s) {
        TrieNode curr = root;
        for (char ch : s.toLowerCase().toCharArray()) {
            int idx = ch - 'a';
            if (curr.children[idx] == null) return null;
            curr = curr.children[idx];
        }
        return curr;
    }

    public static void main(String[] args) {
        TriePrefixTree trie = new TriePrefixTree();
        for (String w : new String[]{"java", "javascript", "kotlin", "scala"}) {
            trie.insert(w);
        }
        System.out.println("search(\"java\"): " + trie.search("java"));
        System.out.println("search(\"jav\"): " + trie.search("jav"));
        System.out.println("startsWith(\"jav\"): " + trie.startsWith("jav"));
        System.out.println("startsWith(\"gro\"): " + trie.startsWith("gro"));
    }
}
