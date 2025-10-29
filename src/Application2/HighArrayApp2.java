package Application2;

import Praktikum2.HighArray2;

public class HighArrayApp2 {

    public static void main(String[] args) {

        int maxSixe = 100;
        HighArray2 arr = new HighArray2(maxSixe);

        arr.insert(70);
        arr.insert(80);
        arr.insert(75);
        arr.insert(55);
        arr.insert(85);
        arr.insert(25);



        System.out.println("\nData sebelum diurutkan");
        arr.display();

//        System.out.println("\nBubble Sort");
//        arr.bubbleSort();
//        arr.display();
//
//        System.out.println("\nSelection Sort");
//        arr.selectionSort();
//        arr.display();
//
        System.out.println("\nInsertion Sort");
        arr.insertionSort();
        arr.display();




    }


}
