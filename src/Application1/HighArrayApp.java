package Application1;

import Praktikum1.HighArray;

public class HighArrayApp {

    public static void main(String[] args) {

        int maxSixe = 100;
        HighArray arr;
        arr = new HighArray(maxSixe);

        arr.insert(70);
        arr.insert(80);
        arr.insert(75);
        arr.insert(55);
        arr.insert(85);
        arr.insert(25);
        arr.insert(30);
        arr.insert(00);
        arr.insert(90);
        arr.insert(40);


        System.out.println("\nData sebelum diurutkan");
        arr.display();
        System.out.println("Size array awal : " + arr.displaySizes());

        int key = 25;
        if(arr.find(key)){
            System.out.println(key + " ditemukan");
        } else{
            System.out.println(key + " tidak ditemukan");
        }

        arr.delete(00);
        arr.delete(80);
        arr.delete(55);

        arr.display();
        System.out.println("Size array akhir : "+ arr.displaySizes());


    }

}
