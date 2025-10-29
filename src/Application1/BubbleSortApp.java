package Application1;

import Praktikum1.BubbleSort;

public class BubbleSortApp {

    public static void main(String[] args) {

        int[] data = new int[10];

        data[0] = 82;
        data[1] = 24;
        data[2] = 13;
        data[3] = 34;
        data[4] = 15;
        data[5] = 66;
        data[6] = 37;
        data[7] = 90;
        data[8] = 51;
        data[9] = 32;


        BubbleSort app = new BubbleSort(data);
        app.sort();
        app.tampilkan();




    }

}
