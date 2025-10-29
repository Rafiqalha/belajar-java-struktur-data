package Praktikum1;

public class BubbleSort {

    int [] data;

    public BubbleSort(int[] data) {

        this.data = data;
    }
    public void sort() {
        int temp;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data.length; j++) {
                if(data[i] < data[j]){
                    temp = data[i];
                    data[i] = data[j];
                    data[j] = temp;
                }
            }
        }
    }
    public void tampilkan() {
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");

        }
    }
}
