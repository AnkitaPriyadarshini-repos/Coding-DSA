public class ConvertBSTToBalancedBST {
    // Node definition
    static class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    // Preorder traversal to print tree
    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // Get inorder traversal of BST - O(n)
    public static void getInorder(Node root, java.util.ArrayList<Integer> inorder) {
        if (root == null) {
            return;
        }
        getInorder(root.left, inorder);
        inorder.add(root.data);
        getInorder(root.right, inorder);
    }

    // Convert sorted inorder (ArrayList) to balanced BST - O(n)
    public static Node createBST(java.util.ArrayList<Integer> inorder, int st, int end) {
        if (st > end) {
            return null;
        }
        int mid = (st + end) / 2;
        Node root = new Node(inorder.get(mid));
        root.left = createBST(inorder, st, mid - 1);
        root.right = createBST(inorder, mid + 1, end);
        return root;
    }

    // Balance the given BST
    public static Node balanceBST(Node root) {
        // inorder seq
        java.util.ArrayList<Integer> inorder = new java.util.ArrayList<>();
        getInorder(root, inorder);

        // sorted inorder -> balanced BST
        root = createBST(inorder, 0, inorder.size() - 1);
        return root;
    }

    public static void main(String[] args) {

        /*
                 8
                / \
               6   10
              /     \
             5       11
            /         \
           3           12
           given BST
        */
        Node root = new Node(8);
        root.left = new Node(6);
        root.left.left = new Node(5);
        root.left.left.left = new Node(3);

        root.right = new Node(10);
        root.right.right = new Node(11);
        root.right.right.right = new Node(12);

        // Now balance it
        root = balanceBST(root);

        /*
                 8
                / \
               5   11
              /   / \
             3  6 10 12
            expected BST
        */
        preorder(root);
    }
}

