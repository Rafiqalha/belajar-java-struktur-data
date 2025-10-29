package Application1;

import Praktikum1.BinarySearch;

public class BinarySearchApp {

    public static void main(String[] args) {
        int[] angka = {10, 20, 30, 40, 50}; // data harus terurut
        BinarySearch arr = new BinarySearch(angka);

        arr.display(); // tampilkan isi array

        int key = 50;
        int result = arr.binarySearch(key);

        if (result != -1) {
            System.out.println("Angka " + key + " ditemukan pada index ke-" + result);
        } else {
            System.out.println("Angka " + key + " tidak ditemukan.");
        }
    }

}
