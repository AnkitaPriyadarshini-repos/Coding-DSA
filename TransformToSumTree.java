public class TransformToSumTree{
    // Definition of Node class
 static class Node {
    int data;
    Node left, right;
    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

// Transform function to convert the tree to sum tree
public static int transform(Node root) {
    if (root == null) {
        return 0;
    }
    int leftChild = transform(root.left);
    int rightChild = transform(root.right);

    int data = root.data;
    root.data = leftChild + rightChild;
    return data + root.data;
}

// Preorder traversal function
public static void preorder(Node root) {
    if (root == null) {
        return;
    }
    System.out.print(root.data + " ");
    preorder(root.left);
    preorder(root.right);
}

// Main method to run the transformation and print preorder
public static void main(String[] args) {
    /*
        1
       / \
      2   3
     /  / \
    4  5 6  7

    Expected sum tree is:
        27
       /  \
     9     13
   /    / \
  0   0 0   0
    */
    Node root = new Node(1);
    root.left = new Node(2);
    root.right = new Node(3);
    root.left.left = new Node(4);
    root.left.right = new Node(5);
    root.right.left = new Node(6);
    root.right.right = new Node(7);

    transform(root);
    preorder(root);
}
}

