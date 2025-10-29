package Praktikum1;

public class SelectionSortApp {

    public static void main(String[] args) {

        int[] data = new int[10];

        data[0] = 51;
        data[1] = 24;
        data[2] = 39;
        data[3] = 44;
        data[4] = 55;
        data[5] = 65;
        data[6] = 37;
        data[7] = 84;
        data[8] = 94;
        data[9] = 32;

        SelectionSort app = new SelectionSort(data);

        app.selectionSort();
        app.display();

    }
}
