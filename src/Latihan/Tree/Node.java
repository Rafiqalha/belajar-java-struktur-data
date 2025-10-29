package Latihan.Tree;

public class Node {

    public int id;
    public String nama;
    public Node left;
    public Node right;

    public void displayNode(){
        System.out.println("{ " + id + ", " + nama + " }");
    }

}
