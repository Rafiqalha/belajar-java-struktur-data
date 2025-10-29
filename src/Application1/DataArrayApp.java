package Application1;

import Praktikum1.DataArray;
import Praktikum1.Mahasiswa;

public class DataArrayApp {
    public static void main(String[] args) {

        int maxSize = 100;
        DataArray arr = new DataArray(maxSize);

        arr.insert(178, "Rafiq", "Lampung");
        arr.insert(177, "haris", "Tulungagung");
        arr.insert(156, "hyuga", "Tokyo");
        arr.insert(145, "Mizukage", "Kirigakure");
        arr.insert(167, "Naruto", "Konoha");
        arr.insert(194, "Gaara", "Malang");
        arr.insert(145, "Sulton", "Japan");
        arr.insert(112, "Ganaa", "Amerika");
        arr.insert(134, "Fuad", "Arab");
        arr.insert(143, "Khadijah", "Turkmenistan");
        arr.insert(198, "Sarah", "Uzbekistan");
        arr.insert(171, "Sona", "Inggris");
        arr.insert(107, "Harry", "Italia");
        arr.insert(111, "Lee", "China");


        System.out.println("\n========== Data Sebelum Diurutkan ==========\n");
        arr.displayArray();

        long searchKey = 178;
        Mahasiswa mhs = arr.find(searchKey);
        if(mhs != null){
            System.out.println("\nKetemu");
            mhs.displayMhs();
        } else{
            System.out.println("ga ketemu " + searchKey);
        }

        searchKey = 177;


        System.out.println("\nHapus Nim : " + searchKey);
        arr.delete(searchKey);
        arr.delete(145);
        arr.delete(156);
        arr.displayArray();

        arr.sortbyNim();
        System.out.println("\n========= Data Setelah Diurutkan ==========\n");
        arr.displayArray();

        System.out.println();
        System.out.println("Sort by Name");

        arr.sortbyName();
        arr.displayArray();





    }
}
