package Praktikum_6;

public class AdvanceSortObject {

    public Mahasiswa[] mhs;
    int nElemen;

    public AdvanceSortObject(int max) {
        mhs = new Mahasiswa[max];
        nElemen = 0;
    }

    public void insert(long nim, String nama, String asal) {
        mhs[nElemen] = new Mahasiswa(nim, nama, asal);
        nElemen++;
    }

    public void swap(int index1, int index2) {
        Mahasiswa temp = mhs[index1];
        mhs[index1] = mhs[index2];
        mhs[index2] = temp;
    }

    public void QuickSortbyName() {
        recQuickSort(0, nElemen - 1);
    }

    public void recQuickSort(int batasKiri, int batasKanan) {
        if (batasKanan - batasKiri <= 0) {
            return;
        } else {
            String pivot = mhs[batasKanan].getNama();
            int partisi = partitionIt(batasKiri, batasKanan, pivot);
            recQuickSort(batasKiri, partisi - 1);
            recQuickSort(partisi + 1, batasKanan);
        }
    }

    public int partitionIt(int batasKiri, int batasKanan, String pivot) {
        int indexKiri = batasKiri - 1;
        int indexKanan = batasKanan;

        while (true) {
            while (indexKiri < batasKanan && mhs[++indexKiri].getNama().compareTo(pivot) < 0) ;
            while (indexKanan > batasKiri && mhs[--indexKanan].getNama().compareTo(pivot) > 0) ;

            if (indexKiri >= indexKanan) {
                break;
            } else {
                swap(indexKiri, indexKanan);
            }

        }
        swap(indexKiri, batasKanan);
        return indexKiri;
    }

    public void ShellSortbyNim() {
        int in, out;
        Mahasiswa temp;
        int h = nElemen / 2;
        while (h > 0) {
            for (out = h; out < nElemen; out++) {
                temp = mhs[out];
                in = out;
                while (in > h - 1 && mhs[in - h].getNim() >= temp.getNim()) {
                    mhs[in] = mhs[in - h];
                    in -= h;
                }
                mhs[in] = temp;
            }
            h /= 2;
        }
    }

    public void ShellSortbyAsal() {
        int in, out;
        Mahasiswa temp;
        int h = nElemen / 2;
        while (h > 0) {
            for (out = h; out < nElemen; out++) {
                temp = mhs[out];
                in = out;
                while (in > h - 1 && mhs[in - h].getAsal().compareTo(temp.getAsal()) >= 0) {
                    mhs[in] = mhs[in - h];
                    in -= h;
                }
                mhs[in] = temp;
            }
            h /= 2;
        }
    }

    public void mergeSortbyName() {
        Mahasiswa[] workSpace = new Mahasiswa[nElemen];
        recMergeSort(workSpace, 0, nElemen - 1);
    }

    public void recMergeSort(Mahasiswa[] workSpace, int lowerBound, int upperBound) {
        if (lowerBound == upperBound) {
            return;
        } else {
            int mid = (lowerBound + upperBound) / 2;
            recMergeSort(workSpace, lowerBound, mid);
            recMergeSort(workSpace, mid + 1, upperBound);
            merge(workSpace, lowerBound, mid + 1, upperBound);
        }
    }

    public void merge(Mahasiswa[] workSpace, int lowIndex, int highIndex, int upperBound) {
        int j = 0;
        int lowerBound = lowIndex;
        int mid = highIndex - 1;
        int nItem = upperBound - lowerBound + 1;
        while (lowIndex <= mid && highIndex <= upperBound) {
            if (mhs[lowIndex].getNama().compareToIgnoreCase(mhs[highIndex].getNama()) < 0) {
                workSpace[j++] = mhs[lowIndex++];
            } else {
                workSpace[j++] = mhs[highIndex++];
            }
        }

        while (lowIndex <= mid) {
            workSpace[j++] = mhs[lowIndex++];
        }
        while (highIndex <= upperBound) {
            workSpace[j++] = mhs[highIndex++];
        }
        for (j = 0; j < nItem; j++) {
            mhs[lowerBound + j] = workSpace[j];
        }
    }

    public void display() {
        System.out.println("+-----------------+--------------------------------+----------------------+");
        System.out.printf("| %-15s | %-30s | %-20s |%n", "NIM", "NAMA", "ASAL");
        System.out.println("+-----------------+--------------------------------+----------------------+");

        for (int i = 0; i < nElemen; i++) {
            mhs[i].displayRow();
        }

        System.out.println("+-----------------+--------------------------------+----------------------+");
    }
}