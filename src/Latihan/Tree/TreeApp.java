package Latihan.Tree;

public class TreeApp {
    public static void main(String[] args) {

        Tree theTree = new Tree();

        theTree.insert(34, "Rafiq");
        theTree.insert(50, "Azka");
        theTree.insert(76, "Budi");
        theTree.insert(12, "Kais");
        theTree.insert(10, "Haris");

        Node minNode = theTree.findMin();
        if (minNode != null) {
            System.out.print("Tree Terkecil : ");
            minNode.displayNode();
            System.out.println("");
        } else {
            System.out.println("Tree kosong");
        }

        Node maxNode = theTree.findMax();
        if (maxNode != null) {
            System.out.print("Tree Terbesar : ");
            maxNode.displayNode();
            System.out.println();
        } else {
            System.out.println("Tree kosong");
        }

        Node findNode = theTree.find(50);
        if (findNode != null) {
            System.out.print("id ketemu : ");
            findNode.displayNode();
            System.out.println();
        } else {
            System.out.println("id tidak ditemukan");
        }
    }

}
