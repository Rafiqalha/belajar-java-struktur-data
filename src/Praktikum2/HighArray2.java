package Praktikum2;

import Praktikum1.HighArray;

public class HighArray2 {

    private int[] arr;
    private int nElemen;

    public HighArray2(int max) {
        arr = new int[max];
        nElemen = 0;
    }

    public void insert(int value) {
        arr[nElemen] = value;
        nElemen++;
    }

    public void display() {
        for (int i = 0; i < nElemen; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public void swap(int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    public void bubbleSort(){
        int counter = 0;
        for (int i = nElemen-1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[j + 1]) {
                    swap(j, j + 1);
                }
                System.out.print("swap ke " + (++counter) + ": ");
                for (int k = 0; k < nElemen; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }

        }
    }

    public void selectionSort(){
        int counter = 0;
        int minIndex;
        for (int i = 0; i < nElemen-1; i++) {
            minIndex = i;
            for (int j = i + 1; j < nElemen; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            swap(minIndex, i);

            System.out.print("swap ke " + (++counter) + ": ");
            for (int k = 0; k < nElemen; k++) {
                System.out.print(arr[k] + " ");
            }
            System.out.println();
        }
    }

    public void insertionSort(){
        int i, curIn;
        for(curIn = 1; curIn < nElemen; curIn++){
            int temp = arr[curIn];
            i = curIn;

            while(i > 0 && arr[i - 1] >= temp){
                arr[i] = arr[i - 1];
                System.out.print("Setelah geser : ");
                for(int j = 0; j < nElemen; j++){
                    System.out.print(arr[j] + " ");
                }
                System.out.println();
                i--;
            }
            arr[i] = temp;

            System.out.print("Setelah insertion tahap ke " + curIn + ": ");
            for(int k = 0; k < nElemen; k++){
                System.out.print(arr[k] + " ");
            }

            System.out.println("\n");

        }
    }

}
