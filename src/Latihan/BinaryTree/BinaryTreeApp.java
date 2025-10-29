package Latihan.BinaryTree;

public class BinaryTreeApp {
    public static void main(String[] args) {
        
        int data = 10;
        BinaryTree bt = new BinaryTree(data);

        bt.insert(12);
        bt.insert(32);
        bt.insert(31);
        bt.insert(14);

        System.out.println("InOrder Transversal : ");
        bt.printInOrder();



    }
}
