package Latihan.Tree;

public class Tree {

    public Node root;

    public Tree() {
        root = null;
    }

    public void insert(int id, String nama) {
        Node node = new Node();
        node.id = id;
        node.nama = nama;

        if (isEmpty()) {
            root = node;
        } else {
            Node current = root;
            Node parent;

            while (true) {
                parent = current;
                if (id < current.id) {
                    current = current.left;
                    if (current == null) {
                        parent.left = node;
                        return;
                    }
                } else if (id > current.id) {
                    current = current.right;
                    if (current == null) {
                        parent.right = node;
                        return;
                    }
                }
            }
        }
    }

    public Node findMax() {
        if (isEmpty()) {
            return null;
        }

        Node current = root;
        Node last = null;

        while (current != null) {
            last = current;
            current = current.right;
        }
        return last;
    }

    public Node findMin() {
        if (isEmpty()) {
            return null;
        }

        Node current = root;
        Node last = null;

        while (current != null) {
            last = current;
            current = current.left;
        }
        return last;
    }

    public Node find(int id) {
        Node current = root;
        if (current.id == id) {
            return current;
        } else {
            while (current.id != id) {
                if (id < current.id) {
                    current = current.left;
                } else {
                    current = current.right;
                }
                if (current == null) {
                    return null;
                }
            }
        }
        return current;
    }

    public boolean isEmpty() {
        return (root == null);
    }

}
