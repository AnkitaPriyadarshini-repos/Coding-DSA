public class PrefixProblem {
    static class Node {
        Node[] children = new Node[26];
        int freq;

        Node() {
            freq = 0;
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
        }
    }

    static Node root = new Node();

    // Insert word into Trie
    public static void insert(String word) {
        Node curr = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
            curr.freq++;
        }
    }

    // Find shortest unique prefix
    public static void findPrefix(Node root, String ans) { //O(L) L = longest word in y trie
        if (root == null) return;

        if (root.freq == 1) {
            System.out.println(ans);
            return;
        }

        for (int i = 0; i < 26; i++) {
            if (root.children[i] != null) {
                findPrefix(root.children[i], ans + (char)(i + 'a'));
            }
        }
    }

    public static void main(String[] args) {
        String[] arr = {"zebra", "dog", "duck", "dove"};

        for (String word : arr) {
            insert(word);
        }

        findPrefix(root, "");
    }
}

