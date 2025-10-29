package Application1;

import Praktikum1.OrderedArray;

public class OrderedArrayApp {
    public static void main(String[] args) {

        OrderedArray order = new OrderedArray(20);

        order.insert(15);
        order.insert(30);
        order.insert(45);
        order.insert(53);
        order.insert(77);
        order.insert(79);
        order.insert(81);

        System.out.println("Array sebelum ditambah :");

        order.displayArray();

        order.insert(66);

        System.out.println("Array sesudah ditambah :");
        order.displayArray();


    }
}
