package Praktikum1;

public class HighArray {

    private int[] arr;
    private int nElemen;

    public HighArray(int max) {
        arr = new int[max];
        nElemen = 0;
    }

    public void insert(int value) {
        arr[nElemen] = value;
        nElemen++;
    }

    public boolean find(int key) {
        int i;
        for (i = 0; i < nElemen; i++) {
            if (arr[i] == key) {
                break;
            }
        }
        if (i == nElemen) {
            return false;
        } else {
            return true;
        }
    }

    public boolean findBinary(long key){

        int low = 0;
        int high = nElemen-1;

        while (low <= high){
            int mid = (low + high)/2;
            if (arr[mid] == key){
                return true;
            } else if(arr[mid] < key){
                low = mid+1;
            }   else {
                high = mid-1;
            }
        }
        return false;
    }

    public boolean delete (int value) {
        int i;
        for (i = 0; i < nElemen; i++) {
            if (value == arr[i]) {
                break;
            }
        }
        if (i == nElemen) {
            return false;
        } else{
            for (int j = i; j < nElemen; j++) {
                arr[j] = arr[j + 1];
            }
            nElemen--;
            return true;
        }
    }

    public void display() {
        for (int i = 0; i < nElemen; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public int displaySizes() {
        return nElemen;

    }

    public void swap(int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    public void bubbleSort(){
        for (int i = nElemen-1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(j, j + 1);
                }
            }
        }
    }

    public void selectionSort(){
        int minIndex;
        for (int i = 0; i < nElemen-1; i++) {
            minIndex = i;
            for (int j = i + 1; j < nElemen; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            swap(minIndex, i);
        }
    }

    public void insertionSort(){
        int i, curIn;
        for(curIn = 1; curIn < nElemen; curIn++){
            int temp = arr[curIn];
            i = curIn;

            while(i > 0 && arr[i - 1] >= temp){
                arr[i] = arr[i - 1];
                i--;
            }
            arr[i] = temp;
        }
    }
}
