package Praktikum1;

public class SelectionSort {

    int[] data;

    public SelectionSort(int[] data) {
        this.data = data;
    }

    public void selectionSort() {
        for (int i = 0; i < data.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < data.length; j++) {
                if (data[j] < data[min]) {
                    min = j;

                    }
                }
            if (min != i) {
                    int temp = data[i];
                    data[i] = data[min];
                    data[min] = temp;
                }

        }

    }

    public void display() {
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }
    }

}
