public class SumNodes {

    // Definition for a binary tree node
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // Function to calculate sum of all nodes
    public static int sum(Node root) {
        if (root == null) {
            return 0;
        }
        int leftSum = sum(root.left);
        int rightSum = sum(root.right);
        return leftSum + rightSum + root.data;
    }

    public static void main(String[] args) {
        // Example tree:
        //      10
        //     /  \
        //    5    13
        //   / \     \
        //  2   7     16

        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(13);
        root.left.left = new Node(2);
        root.left.right = new Node(7);
        root.right.right = new Node(16);

        System.out.println(sum(root)); //  Output: 53
    }
}