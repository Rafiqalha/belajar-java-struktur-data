package Praktikum1;

public class DataArray {

    private Mahasiswa[] mhs;
    private int nElemen;


    public DataArray(int max) {
        mhs = new Mahasiswa[max];
        nElemen = 0;
    }

    public Mahasiswa find (long searchNim){
        int i;
        for (i = 0; i < nElemen; i++) {
            if (mhs[i].getNim() == searchNim) {
                break;
            }
        }
        if (i == nElemen) {
            return null;
        } else{
            return mhs[i];
        }
    }

    public void insert(long nim, String nama, String asal){
        mhs[nElemen] = new Mahasiswa(nim, nama, asal);
        nElemen++;
    }

    public boolean delete(long searchNim){
        int i;
        for (i = 0; i < nElemen; i++) {
            if (mhs[i].getNim() == searchNim) {
                break;
            }
        }
        if (i == nElemen) {
            return false;
        } else{
            for (int j = i; j < nElemen; j++) {
                mhs[j] =  mhs[j+1];
            }
            nElemen--;
            return true;
        }
    }


    public void swap(int index1, int index2){
        Mahasiswa temp = mhs[index1];
        mhs[index1] = mhs[index2];
        mhs[index2] = temp;
    }

    public void sortbyNim() {

        for (int i = 0; i < nElemen; i++) {
            for (int j = 0; j < nElemen - 1; j++) {
                if (mhs[i].getNim() < mhs[j].getNim()) {
                    swap(i,j);
                }
            }
        }
    }

    public void sortbyName() {
        int minIndex;
        for (int i = 0; i < nElemen-1; i++) {
            minIndex = i;
            for (int j = i+1; j < nElemen; j++) {
                if (mhs[j].getNama().compareToIgnoreCase(mhs[minIndex].getNama()) < 0) {
                    minIndex = j;
                }
            }
            swap(i, minIndex);
        }
    }

    public void displayArray(){
        for (int i = 0; i < nElemen; i++) {
            mhs[i].displayMhs();
        }

    }
}
