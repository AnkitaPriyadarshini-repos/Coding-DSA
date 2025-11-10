// Binary Tree Traversal implemntion - inludes preorder, inorder, postorder, levelorder
import java.util.*;
import java.util.LinkedList;
// Node class represents a node in the binary tree
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class BinaryTree {
    private int idx; 

    public BinaryTree() {
        this.idx = -1;
    }

    public Node buildTree(int nodes[]) {
        idx++;

        if (idx >= nodes.length) {
            return null;
        }
        if (nodes[idx] == -1) {
            return null;
        }
        Node newNode = new Node(nodes[idx]);
        newNode.left = buildTree(nodes);
        newNode.right = buildTree(nodes);
        return newNode;
    }

    // Preorder Traversal: Root -> Left -> Right
    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // Inorder Traversal: Left -> Root -> Right
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Postorder Traversal: Left -> Right -> Root
    public static void postorder(Node root) {
        if (root == null) {
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    // Level Order Traversal (prints levels on separate lines)
    public static void levelOrder(Node root) {
        if (root == null) {
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null); // level delimiter
        while (!q.isEmpty()) {
            Node currNode = q.remove();
            if (currNode == null) {
                System.out.println(); // end of current level
                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                System.out.print(currNode.data + " ");
                if (currNode.left != null) {
                    q.add(currNode.left);
                }
                if (currNode.right != null) {
                    q.add(currNode.right);
                }
            }
        }
    }
}

// Public class — must match filename BinaryTreeTraversal.java
public class BinaryTreeTraversal {
    public static void main(String[] args) {
        // Example tree represented in preorder with -1 as null marker:
        // {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1}
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};

        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);

        System.out.println("Preorder Traversal:");
        BinaryTree.preorder(root);
        System.out.println();

        System.out.println("Inorder Traversal:");
        BinaryTree.inorder(root);
        System.out.println();

        System.out.println("Postorder Traversal:");
        BinaryTree.postorder(root);
        System.out.println();

        System.out.println("Level Order Traversal:");
        BinaryTree.levelOrder(root);
    }
}