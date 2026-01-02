public class startsWithProblem {
    static class Node {
        Node[] children = new Node[26];
        boolean eow = false;
        int freq = 0;

        Node() {
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
        }
    }

    static Node root = new Node();

    // INSERT WORD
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
        curr.eow = true;
    }

    // SEARCH WORD
    public static boolean search(String word) {
        Node curr = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null)
                return false;
            curr = curr.children[idx];
        }
        return curr.eow;
    }

    // STARTS WITH
    public static boolean startsWith(String prefix) {
        Node curr = root;
        for (int i = 0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';
            if (curr.children[idx] == null)
                return false;
            curr = curr.children[idx];
        }
        return true;
    }

    // SHORTEST UNIQUE PREFIX
    public static void findPrefix(Node root, String ans) {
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

    // MAIN FUNCTION
    public static void main(String[] args) {

        String words[] = {"apple", "app", "mango", "man", "woman"};

        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }

        String prefix1 = "app";
        String prefix2 = "moon";

        System.out.println(startsWith(prefix1));  // true
        System.out.println(startsWith(prefix2));  // false
    }
}
