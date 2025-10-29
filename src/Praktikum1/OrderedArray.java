package Praktikum1;

public class OrderedArray {

    public int[] arr;
    public int nElemen;

    public OrderedArray(int max) {
        arr = new int[max];
        nElemen = 0;

    }

    public void insert(int data) {
        int i;
        for (i = 0; i < nElemen; i++) {
            if (arr[i] > data) {
                break;
            }
        }
        for (int j = nElemen; j > i; j--) {
            arr[j] = arr[j - 1];
        }
        arr[i] = data;
        nElemen++;
    }

    public void displayArray() {
        for (int i = 0; i < nElemen; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
