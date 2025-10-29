package Praktikum1;

public class BinarySearch {
    private int[] data;

    public BinarySearch(int[] data) {
        this.data = data;
    }

    public void display() {
        System.out.print("Isi Array: ");
        for (int num : data) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public int binarySearch(int key) {
        int low = 0;
        int high = data.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (data[mid] == key) {
                return mid;
            } else if (data[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }



}
