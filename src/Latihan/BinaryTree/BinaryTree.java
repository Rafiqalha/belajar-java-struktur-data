package Latihan.BinaryTree;

public class BinaryTree {

    private Node root;

    public BinaryTree(int data) {
        this.root = null;
    }

    public void insert(int data) {
        root = insertRec(root, data);
    }

    public void inOrderRec(Node node) {
        if (node != null) {
            inOrderRec(node.left);
            System.out.print(node.data + " ");
            inOrderRec(node.right);
        }
    }

    public Node insertRec(Node current, int data) {
        if (current == null) {
            return new Node(data);
        }

        if (data < current.data) {
            current.left = insertRec(current.left, data);
        } else if (data > current.data) {
            current.right = insertRec(current.right, data);
        }

        return current;
    }

    public void printInOrder() {
        inOrderRec(root);
    }

}
